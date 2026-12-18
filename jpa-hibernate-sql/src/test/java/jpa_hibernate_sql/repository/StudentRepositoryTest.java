package com.example.jpahibernatesql.repository;

import com.example.jpahibernatesql.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository repository;

    @Test
    void testSaveAndFindStudent() {
        Student student = new Student(
                "Sanjay",
                "sanjay@gmail.com",
                "CSE",
                21
        );

        Student saved = repository.save(student);

        assertNotNull(saved.getId());
        assertEquals("Sanjay",
                repository.findById(saved.getId()).get().getName());
    }

    @Test
    void testFindByDepartment() {
        repository.save(new Student(
                "Arun", "arun@gmail.com", "CSE", 21
        ));

        repository.save(new Student(
                "Kumar", "kumar@gmail.com", "ECE", 22
        ));

        List<Student> students =
                repository.findByDepartment("CSE");

        assertEquals(1, students.size());
    }

    @Test
    void testCustomJpqlQuery() {
        repository.save(new Student(
                "Ravi", "ravi@gmail.com", "CSE", 22
        ));

        List<Student> students =
                repository.findStudentsByAge(21);

        assertEquals(1, students.size());
    }

    @Test
    void testSearchByName() {
        repository.save(new Student(
                "Sanjay", "sanjay2@gmail.com", "CSE", 21
        ));

        List<Student> students =
                repository.searchByName("san");

        assertEquals(1, students.size());
    }
}
