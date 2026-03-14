package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {

    @GetMapping("/")
    public String home() {
        return "Spring MVC Library Application Running";
    }

    @GetMapping("/library")
    public String library() {
        return "Library endpoint working!";
    }
}