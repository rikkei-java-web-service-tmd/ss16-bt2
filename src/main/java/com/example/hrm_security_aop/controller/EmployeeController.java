package com.example.hrm_security_aop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    // API noi bo: can Basic Auth bang tai khoan alice hoac bob.
    @GetMapping
    public List<String> getEmployees() {
        return List.of("Nguyen Van An", "Tran Thi Binh", "Le Van Cuong");
    }
}
