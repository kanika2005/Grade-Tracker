package com.example.gradetracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class ViewController {

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/default")
    public String defaultAfterLogin(HttpServletRequest request) {
        String role = request.getUserPrincipal() != null ? request.isUserInRole("ROLE_TEACHER") ? "teacher" : (request.isUserInRole("ROLE_STUDENT") ? "student" : "") : "";
        if ("teacher".equals(role)) return "redirect:/teacher/dashboard";
        if ("student".equals(role)) return "redirect:/student/dashboard";
        return "login";
    }
}
