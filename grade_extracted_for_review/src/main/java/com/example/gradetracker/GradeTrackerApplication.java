package com.example.gradetracker;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.gradetracker.model.User;
import com.example.gradetracker.model.Student;
import com.example.gradetracker.model.Marks;
import com.example.gradetracker.repository.UserRepository;
import com.example.gradetracker.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class GradeTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GradeTrackerApplication.class, args);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Seeder: does NOT hard-code passwords. It reads defaults from properties; if absent generates random passwords and prints them.
    @Bean
    CommandLineRunner seed(UserRepository userRepo, StudentRepository studentRepo, PasswordEncoder encoder,
                          @Value("${default.teacher.password:}") String teacherPwd,
                          @Value("${default.student.password:}") String studentPwd) {
        return args -> {
            // Create sample students if none exist
            if (studentRepo.count() == 0) {
                List<Student> students = new ArrayList<>();
                students.add(new Student(null, "Alice Sharma", "R001", "alice@example.com", "CSE", new Marks(85,78,90,72,88,80,92,75,68,81)));
                students.add(new Student(null, "Bob Verma", "R002", "bob@example.com", "CSE", new Marks(68,74,70,65,71,69,75,62,58,70)));
                for (Student s : students) {
                    s.calculateDerivedFields();
                    studentRepo.save(s);
                }
            }

            // Teacher user
            if (userRepo.findByUsername("teacher").isEmpty()) {
                String pwd = teacherPwd != null && !teacherPwd.isBlank() ? teacherPwd : generatePwd();
                User teacher = new User(null, "teacher", encoder.encode(pwd), "ROLE_TEACHER", "Teacher User");
                userRepo.save(teacher);
                System.out.println("[SEED] Teacher credentials -> username=teacher password=(shown only at startup) " + pwd);
            }

            // For each student create a corresponding user if not exists.
            studentRepo.findAll().forEach(s -> {
                String username = s.getRollNo();
                if (userRepo.findByUsername(username).isEmpty()) {
                    String pwd = studentPwd != null && !studentPwd.isBlank() ? studentPwd : generatePwd();
                    User stuUser = new User(null, username, encoder.encode(pwd), "ROLE_STUDENT", s.getName());
                    userRepo.save(stuUser);
                    System.out.println("[SEED] Student credentials -> username=" + username + " password=(shown only at startup) " + pwd);
                }
            });
        };
    }

    private static String generatePwd() {
        return UUID.randomUUID().toString().substring(0,8);
    }
}
