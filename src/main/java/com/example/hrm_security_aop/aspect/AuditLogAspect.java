package com.example.hrm_security_aop.aspect;

import java.time.LocalDateTime;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditLogAspect {

    // Chay sau khi API lay danh sach nhan vien duoc goi thanh cong.
    @After("execution(* com.example.hrm_security_aop.controller.EmployeeController.getEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication != null ? authentication.getName() : "unknown";

        System.out.println("[AUDIT LOG] Tài khoản '" + username
                + "' đã gọi hàm '" + methodName
                + "' vào lúc " + LocalDateTime.now() + ".");
    }
}
