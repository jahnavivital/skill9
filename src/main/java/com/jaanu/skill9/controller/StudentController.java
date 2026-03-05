package com.example.skill9.controller;

import com.example.skill9.model.Student;
import com.example.skill9.repository.StudentRepository;
import com.example.skill9.exception.StudentNotFoundException;
import com.example.skill9.exception.InvalidInputException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {

        if (id <= 0) {
            throw new InvalidInputException("Student ID must be positive");
        }

        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID: " + id));
    }
}