package com.rubeshka.springapp.controllers;

import com.rubeshka.springapp.model.Master;
import com.rubeshka.springapp.service.MasterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/masters")
public class MasterController {
    @Autowired
    private MasterService service;

    @GetMapping
    public List<Master> list() {
        return service.getAll();
    }

    @PostMapping
    public Master create(@Valid @RequestBody Master master) {
        service.sendEmail(master.getName());
        return service.save(master);
    }

    // Hello World
    @GetMapping("/hello")
    public String hello() {
        return "Hello! Welcome to Beauty Studio API";
    }

    // Parameter (@RequestParam)
// Вызов: http://localhost:8080/api/masters/greet?name=Viktoria
    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        return "Hello, " + name + "!";
    }
}