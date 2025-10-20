package com.example.lab500.repository;

import com.example.lab500.model.Operator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperatorRepository extends JpaRepository<Operator, Long> {
    // при желании:
    // boolean existsByName(String name);
}
