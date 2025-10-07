package com.example.gradetracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gradetracker.model.Student;
import com.example.gradetracker.model.Marks;
import com.example.gradetracker.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> findAll() { return repo.findAll(); }
    public Optional<Student> findById(String id) { return repo.findById(id); }
    public Optional<Student> findByRollNo(String rollNo) { return repo.findByRollNo(rollNo); }

    public Student save(Student s) {
        if (s.getMarks() != null) s.calculateDerivedFields();
        return repo.save(s);
    }

    // called by teacher to update marks
    public Student updateMarks(String studentId, Marks marks) {
        Student s = repo.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setMarks(marks);
        s.calculateDerivedFields();
        return repo.save(s);
    }

    public void deleteById(String id) { repo.deleteById(id); }
}
