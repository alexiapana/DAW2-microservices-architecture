package com.DAWApp.user_service.controller;

import com.DAWApp.user_service.model.User;
import com.DAWApp.user_service.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
 
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    // GET toate userii
    @GetMapping
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
public ResponseEntity<User> getUserById(@PathVariable Long id) {
    System.out.println("Cerere primita pentru ID=" + id);
    return repository.findById(id)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
}



    // POST creare user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return repository.save(user);
    }
}
