package com.example.studentcrud.controller;
import com.example.studentcrud.entity.Student;
import com.example.studentcrud.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {
 private final StudentService service;
 public StudentController(StudentService service){this.service=service;}
 @PostMapping public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student){return new ResponseEntity<>(service.addStudent(student),HttpStatus.CREATED);}
 @GetMapping public ResponseEntity<List<Student>> getAllStudents(){return ResponseEntity.ok(service.getAllStudents());}
 @GetMapping("/{id}") public ResponseEntity<Student> getStudentById(@PathVariable Long id){return ResponseEntity.ok(service.getStudentById(id));}
 @PutMapping("/{id}") public ResponseEntity<Student> updateStudent(@PathVariable Long id,@Valid @RequestBody Student student){return ResponseEntity.ok(service.updateStudent(id,student));}
 @DeleteMapping("/{id}") public ResponseEntity<String> deleteStudent(@PathVariable Long id){return ResponseEntity.ok(service.deleteStudent(id));}
}