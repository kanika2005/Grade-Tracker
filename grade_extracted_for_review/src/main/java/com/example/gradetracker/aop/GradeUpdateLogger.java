package com.example.gradetracker.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.gradetracker.service.NotificationService;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GradeUpdateLogger {
	@Autowired
	private NotificationService notificationService;

    @Before("execution(* com.example.gradetracker.service.StudentService.updateMarks(..))")
    public void logBeforeUpdate(JoinPoint jp) {
        Object[] args = jp.getArgs();
        String studentId = args.length > 0 ? String.valueOf(args[0]) : "unknown";
        String msg = "[GradeUpdate] Teacher updated marks for studentId=" + studentId;
        System.out.println(msg);
        if (notificationService != null) notificationService.add(msg);
    }
}
