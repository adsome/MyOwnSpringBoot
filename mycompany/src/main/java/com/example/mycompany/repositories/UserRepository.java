package com.example.mycompany.repositories;


import com.example.mycompany.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA automatically provides: save(), findById(), findAll(), delete()

    // Custom query method based on convention
    User findByUsername(String username);
}