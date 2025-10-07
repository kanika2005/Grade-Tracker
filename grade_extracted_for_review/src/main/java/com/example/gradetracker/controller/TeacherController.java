package com.example.gradetracker.controller;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.gradetracker.service.StudentService;
import com.example.gradetracker.repository.UserRepository;
import com.example.gradetracker.model.Student;
import com.example.gradetracker.model.Marks;
import com.example.gradetracker.model.User;

import java.util.Map;
import java.util.UUID;
import com.example.gradetracker.service.NotificationService;

@Controller
@RequestMapping("/teacher")
public class TeacherController {

    private final StudentService studentService;
	@Autowired
	private NotificationService notificationService;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public TeacherController(StudentService studentService, UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.studentService = studentService;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }



    @GetMapping("/dashboard")
    public String dashboard(Model m) {
        m.addAttribute("students", studentService.findAll());
        return "teacher_dashboard";
    }

    @GetMapping("/register")
    public String teacherRegisterForm(Model model) {
        model.addAttribute("teacher", new User());
        return "teacher_register";
    }

    @PostMapping("/register")
    public String registerTeacherForm(@ModelAttribute("teacher") User teacher, Model model) {
        // Validate
        if (teacher.getUsername() == null || teacher.getPassword() == null || teacher.getFullName() == null) {
            model.addAttribute("error", "All fields are required");
            return "teacher_register";
        }

        // Check username exists
        if (userRepo.findByUsername(teacher.getUsername()).isPresent()) {
            model.addAttribute("error", "Username already exists");
            return "teacher_register";
        }

        // Encode password and set role
        teacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
        teacher.setRole("ROLE_TEACHER");

        userRepo.save(teacher);

        // Redirect to dashboard or success page
        return "redirect:/teacher/dashboard";
    }



    @GetMapping("/student/edit/{id}")
    public String editStudent(@PathVariable String id, Model m) {
        Student s = studentService.findById(id).orElseThrow();
        m.addAttribute("student", s);
        return "edit_student"; // <-- CORRECTED
    }

    @PostMapping("/student/update/{id}")
    public String updateMarks(@PathVariable String id, @ModelAttribute Student updatedStudent) {
        Student existingStudent = studentService.findById(id).orElseThrow();
        existingStudent.setName(updatedStudent.getName());
        existingStudent.setRollNo(updatedStudent.getRollNo());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setDepartment(updatedStudent.getDepartment());
        existingStudent.setMarks(updatedStudent.getMarks());
        existingStudent.calculateDerivedFields();
        studentService.save(existingStudent);
        return "redirect:/teacher/dashboard";
    }

    @GetMapping("/student/add")
    public String addStudentForm(Model m) {
        m.addAttribute("student", new Student());
        return "edit_student"; // <-- CORRECTED
    }

    @PostMapping("/student/add")
    public String addStudent(@ModelAttribute Student student, RedirectAttributes attrs) {
        student.calculateDerivedFields();
        studentService.save(student);

        String tempPassword = UUID.randomUUID().toString().substring(0, 8);

        String hashedPassword = passwordEncoder.encode(tempPassword);
        User newUser = new User(null, student.getRollNo(), hashedPassword, "ROLE_STUDENT", student.getName());
        userRepo.save(newUser);

        attrs.addFlashAttribute("newStudentRollNo", student.getRollNo());
        attrs.addFlashAttribute("newStudentPassword", tempPassword);

        return "redirect:/teacher/dashboard";
    }

    @GetMapping("/student/delete/{id}")
    public String deleteStudent(@PathVariable("id") String id) {
        studentService.deleteById(id);
        return "redirect:/teacher/dashboard";
    }


    @GetMapping("/teacher/view-passwords")
    public String viewPasswords(Model model) {
        // For security, we will NOT display stored hashed passwords. Teacher can reset/view temporary passwords.
        java.util.List<User> students = userRepo.findByRole("ROLE_STUDENT");
        model.addAttribute("students", students);
        try { model.addAttribute("notifications", notificationService.getRecent()); } catch(Exception e) { model.addAttribute("notifications", new java.util.ArrayList<>()); }
        return "view_passwords";
    }



}
