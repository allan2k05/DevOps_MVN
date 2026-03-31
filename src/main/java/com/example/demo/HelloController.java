package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/student")
    public String displayStudent() {
        return "ID: 101\n"
             + "Name: Joe\n"
             + "Department: CSE-A\n"
             + "College: LICET";
    }
}
