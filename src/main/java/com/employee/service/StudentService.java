package com.employee.service;

import com.employee.model.Student;
import com.employee.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id);
    }

    public Student updateStudent(Long id, Student student) {
        return repository.update(id, student);
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
