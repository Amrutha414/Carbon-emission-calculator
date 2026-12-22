package com.carbon.app.controller;

import com.carbon.app.service.CalculatorService;
import com.carbon.app.repository.EmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class CalculatorController {

    @Autowired
    private CalculatorService service;

    @Autowired
    private EmissionRepository repo;

    @PostMapping("/api/calculate")
    public double calculate(@RequestParam double electricity,
                            @RequestParam double fuel,
                            @RequestParam double waste) {
        return service.calculate(electricity, fuel, waste);
    }

    @PostMapping("/api/log-emission")
    public double logEmission(@RequestParam Long userId,
                              @RequestParam double electricity,
                              @RequestParam double fuel,
                              @RequestParam double waste) {
        return service.logEmission(userId, electricity, fuel, waste);
    }

    @GetMapping("/api/history/{userId}")
    public Object history(@PathVariable Long userId) {
        return repo.findByUserIdOrderByCreatedAt(userId);
    }
}