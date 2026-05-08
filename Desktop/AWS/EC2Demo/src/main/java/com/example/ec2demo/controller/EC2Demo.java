package com.example.ec2demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ec2")
public class EC2Demo {
    @GetMapping("/check")
    public String check(){
        System.out.println("works fine");
        return "works fine";
    }
}
