package jpa_hibernate_sql.controller;

import jpa_hibernate_sql.entity.Student;
import jpa_hibernate_sql.repository.StudentRepository;
import jpa_hibernate_sql.exception.ResourceNotFoundException;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with ID: " + id
                        )
                );
    }
}
