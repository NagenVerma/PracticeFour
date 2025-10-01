package com.example.PracticeTwo.PracticeTwo.HealthCheck;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health-Check")
public class HealthCheck {
    @GetMapping
    public String get(){
        return "The server is running fine bsdk";
    }
}
