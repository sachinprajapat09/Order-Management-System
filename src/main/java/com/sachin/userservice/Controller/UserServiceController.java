package com.sachin.userservice.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserServiceController {

    @GetMapping("/api/users/health")
    public String health(){
        return "Spring boot project is running ";
    }
}
