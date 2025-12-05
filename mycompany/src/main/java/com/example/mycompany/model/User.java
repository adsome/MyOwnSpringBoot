package com.example.mycompany.model;

import jakarta.persistence.*;

@Entity
@Table(name="Employees", uniqueConstraints = {@UniqueConstraint(columnNames = "username", name = "unique_username_constraint")})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;

    // Standard getters and setters (omitted for brevity)
    // Constructor (omitted for brevity)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Constructor for easy creation
    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }
    public User() {}
}