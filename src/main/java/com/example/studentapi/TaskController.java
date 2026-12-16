
package com.example.studentapi;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    // Constructor injection
    public TaskController(TaskService service) {
        this.service = service;
    }

    // 1. Get all tasks
    @GetMapping
    public List<Task> all() {
        return service.all();
    }

    // 2. Get one task by ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> one(@PathVariable Long id) {
        return ResponseEntity.ok(service.get(id));
    }

    // 3. Create a new task
    @PostMapping
    public ResponseEntity<Task> create(
            @Valid @RequestBody Task task) {

        Task saved = service.create(task);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    // 4. Update an existing task
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(
            @PathVariable Long id,
            @Valid @RequestBody Task task) {

        Task updated = service.update(id, task);

        return ResponseEntity.ok(updated);
    }

    // 5. Delete a task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }
}
