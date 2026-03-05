package com.app.Job_Portal_API.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class WebsiteController {
    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome everyone";
    }

    @GetMapping("/special")
    public String special(){
        return "Welcome special authenticated users";
    }
}

