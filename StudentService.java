package com.example.studentcrud.service;
import com.example.studentcrud.entity.Student;
import com.example.studentcrud.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
 private final StudentRepository repository;
 public StudentService(StudentRepository repository){this.repository=repository;}
 public Student addStudent(Student student){
  if(repository.existsByEmail(student.getEmail())) throw new IllegalArgumentException("A student with this email already exists");
  return repository.save(student);
 }
 public List<Student> getAllStudents(){return repository.findAll();}
 public Student getStudentById(Long id){return repository.findById(id).orElseThrow(()->new RuntimeException("Student not found with id: "+id));}
 public Student updateStudent(Long id,Student details){
  Student existing=getStudentById(id);
  existing.setName(details.getName()); existing.setEmail(details.getEmail());
  existing.setDepartment(details.getDepartment()); existing.setAge(details.getAge());
  return repository.save(existing);
 }
 public String deleteStudent(Long id){Student student=getStudentById(id);repository.delete(student);return "Student deleted successfully";}
}