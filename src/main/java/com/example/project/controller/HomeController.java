package com.example.project.controller;

import com.example.project.services.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Autowired
    HomeService services;

    @RequestMapping("/ch1")
    public String callM1() {
        return services.m1();
    }

    @RequestMapping("/ch2")
    public String callM2() {
        return services.m2();
    }
}