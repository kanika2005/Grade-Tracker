package com.example.gradetracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.security.Principal;

import com.example.gradetracker.service.StudentService;
import com.example.gradetracker.model.Student;

@Controller
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) { this.studentService = studentService; }

    @GetMapping("/dashboard")
    public String dashboard(Model m, Principal p) {
        String rollNo = p.getName();
        Student s = studentService.findByRollNo(rollNo).orElseThrow(() -> new RuntimeException("Student not found"));
        m.addAttribute("student", s);
        return "student_dashboard";
    }
}
