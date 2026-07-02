package com.employee.repository;


import com.employee.model.Student;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    public Student save(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    public List<Student> findAll() {
        return students;
    }

    public Student findById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Student update(Long id, Student updated) {
        Student existing = findById(id);
        if (existing != null) {
            existing.setName(updated.getName());
            existing.setAge(updated.getAge());
        }
        return existing;
    }

    public void deleteById(Long id) {
        students.removeIf(s -> s.getId().equals(id));
    }
}