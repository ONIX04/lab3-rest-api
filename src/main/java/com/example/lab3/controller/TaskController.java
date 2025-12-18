package com.example.lab3.controller;

import com.example.lab3.model.Task;
import com.example.lab3.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Об’єднує @Controller та @ResponseBody [cite: 32]
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    @GetMapping // Отримання всіх завдань [cite: 33]
    public List<Task> getAll() {
        return repository.findAll();
    }

    @PostMapping // Створення нового завдання [cite: 33]
    public ResponseEntity<Task> create(@RequestBody Task task) {
        return new ResponseEntity<>(repository.save(task), HttpStatus.CREATED); // Повертаємо 201 статус [cite: 10]
    }

    @DeleteMapping("/{id}") // Видалення за ID [cite: 33, 34]
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}