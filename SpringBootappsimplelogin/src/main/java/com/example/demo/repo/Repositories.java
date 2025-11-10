package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity_class;

public interface Repositories extends JpaRepository<Entity_class, Long> {
    Entity_class findByNameAndPassword(String name, String password); // ✅ match field names
}
