package com.example.demo;


import com.example.demo.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final Map<Long, User> userStore = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    // Seed some users (optional)
    public UserController() {
        long id1 = idCounter.getAndIncrement();
        userStore.put(id1, new User(id1, "Alice", "alice@example.com"));

        long id2 = idCounter.getAndIncrement();
        userStore.put(id2, new User(id2, "Bob", "bob@example.com"));
    }

    @GetMapping
    public List<User> getAll() {
        return new ArrayList<>(userStore.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {
        User user = userStore.get(id);
        if (user == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User input) {
        long id = idCounter.getAndIncrement();
        input.setId(id);
        userStore.put(id, input);
        return ResponseEntity.status(HttpStatus.CREATED).body(input);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User input) {
        User existing = userStore.get(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setName(input.getName());
        existing.setEmail(input.getEmail());
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        User removed = userStore.remove(id);
        if (removed == null) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
