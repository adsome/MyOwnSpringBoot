package com.example.mycompany.controllers;

import com.example.mycompany.model.User;
import com.example.mycompany.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Combines @Controller and @ResponseBody
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET http://localhost:8080/api/users
    @GetMapping
    public List<User> getAllUsers() {
        // Delegates business logic (reading) to the Service
        return userService.findAllUsers();
    }

    // GET http://localhost:8080/api/users/101
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.findUserById(id)
                .map(ResponseEntity::ok) // returns 200 OK with User body
                .orElseGet(() -> ResponseEntity.notFound().build()); // returns 404 Not Found
    }

    // POST http://localhost:8080/api/users
    @PostMapping
    public User createUser(@RequestBody User user) {
        // @RequestBody binds the incoming JSON to the User object
        // Delegates business logic (creation/validation) to the Service
        return userService.saveUser(user);
    }

    // DELETE http://localhost:8080/api/users/101
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build(); // returns 204 No Content
    }
}
