package com.example.jpahibernatesql.entity;
import com.example.jpahibernatesql.repository.StudentRepository;
import com.example.jpahibernatesql.service.StudentService;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    @Min(1)
    @Max(100)
    private int age;

    public Student() {
    }

    public Student(String name, String email,
                   String department, int age) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @ExtendWith(MockitoExtension.class)
    static
    class StudentServiceTest {

        @Mock
        private StudentRepository studentRepository;

        @InjectMocks
        private StudentService studentService;

        @Test
        void testGetAllStudents() {
            List<Student> students = List.of(
                    new Student("Arun", "arun@gmail.com", "CSE", 21),
                    new Student("Bala", "bala@gmail.com", "IT", 22)
            );

            Mockito.when(studentRepository.findAll()).thenReturn(students);

            List<Student> result = studentService.getAllStudents();

            Assertions.assertEquals(2, result.size());
            Mockito.verify(studentRepository, Mockito.times(1)).findAll();
        }

        @Test
        void testGetStudentById() {
            Student student = new Student("Arun", "arun@gmail.com", "CSE", 21);
            student.setId(1L);

            Mockito.when(studentRepository.findById(1L))
                    .thenReturn(Optional.of(student));

            Student result = studentService.getStudentById(1L);

            Assertions.assertEquals("Arun", result.getName());
            Mockito.verify(studentRepository).findById(1L);
        }

        @Test
        void testGetStudentByIdNotFound() {
            Mockito.when(studentRepository.findById(10L))
                    .thenReturn(Optional.empty());

            Assertions.assertThrows(ResourceNotFoundException.class,
                    () -> studentService.getStudentById(10L));

            Mockito.verify(studentRepository).findById(10L);
        }

        @Test
        void testSaveStudent() {
            Student student = new Student("Arun", "arun@gmail.com", "CSE", 21);

            Mockito.when(studentRepository.save(student)).thenReturn(student);

            Student result = studentService.saveStudent(student);

            Assertions.assertEquals("Arun", result.getName());
            Mockito.verify(studentRepository).save(student);
        }

        @Test
        void testSaveNullStudent() {
            Assertions.assertThrows(IllegalArgumentException.class,
                    () -> studentService.saveStudent(null));

            Mockito.verify(studentRepository, Mockito.never()).save(ArgumentMatchers.any());
        }

        @Test
        void testUpdateStudent() {
            Student existing = new Student("Arun", "arun@gmail.com", "CSE", 21);
            existing.setId(1L);

            Student updated = new Student("Kumar", "kumar@gmail.com", "IT", 22);

            Mockito.when(studentRepository.findById(1L))
                    .thenReturn(Optional.of(existing));
            Mockito.when(studentRepository.save(existing)).thenReturn(existing);

            Student result = studentService.updateStudent(1L, updated);

            Assertions.assertEquals("Kumar", result.getName());
            Assertions.assertEquals("IT", result.getDepartment());
            Assertions.assertEquals(22, result.getAge());

            Mockito.verify(studentRepository).save(existing);
        }

        @Test
        void testDeleteStudent() {
            Student student = new Student("Arun", "arun@gmail.com", "CSE", 21);
            student.setId(1L);

            Mockito.when(studentRepository.findById(1L))
                    .thenReturn(Optional.of(student));

            studentService.deleteStudent(1L);

            Mockito.verify(studentRepository).delete(student);
        }

        @Test
        void testGetStudentsByDepartment() {
            List<Student> students = List.of(
                    new Student("Arun", "arun@gmail.com", "CSE", 21)
            );

            Mockito.when(studentRepository.findByDepartment("CSE"))
                    .thenReturn(students);

            List<Student> result =
                    studentService.getStudentsByDepartment("CSE");

            Assertions.assertEquals(1, result.size());
            Mockito.verify(studentRepository).findByDepartment("CSE");
        }

        @Test
        void testGetStudentsByAge() {
            List<Student> students = List.of(
                    new Student("Arun", "arun@gmail.com", "CSE", 21)
            );

            Mockito.when(studentRepository.findStudentsByAge(20))
                    .thenReturn(students);

            List<Student> result = studentService.getStudentsByAge(20);

            Assertions.assertEquals(1, result.size());
            Mockito.verify(studentRepository).findStudentsByAge(20);
        }

        @Test
        void testSearchStudentsByName() {
            List<Student> students = List.of(
                    new Student("Arun", "arun@gmail.com", "CSE", 21)
            );

            Mockito.when(studentRepository.searchByName("Arun"))
                    .thenReturn(students);

            List<Student> result =
                    studentService.searchStudentsByName("Arun");

            Assertions.assertEquals(1, result.size());
            Mockito.verify(studentRepository).searchByName("Arun");
        }

        @Test
        void testSearchStudentsByEmptyName() {
            Assertions.assertThrows(IllegalArgumentException.class,
                    () -> studentService.searchStudentsByName(" "));

            Mockito.verify(studentRepository, Mockito.never()).searchByName(ArgumentMatchers.any());
        }
    }
}
