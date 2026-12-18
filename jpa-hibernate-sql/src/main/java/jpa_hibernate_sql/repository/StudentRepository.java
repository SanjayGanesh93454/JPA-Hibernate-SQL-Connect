
package com.example.jpahibernatesql.repository;

import com.example.jpahibernatesql.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    List<Student> findByDepartment(String department);

    @Query("SELECT s FROM Student s WHERE s.age >= :age")
    List<Student> findStudentsByAge(@Param("age") int age);

    @Query("SELECT s FROM Student s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Student> searchByName(@Param("name") String name);
}
