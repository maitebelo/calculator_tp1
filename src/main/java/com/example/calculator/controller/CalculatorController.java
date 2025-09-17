package com.example.calculator.controller;

import com.example.calculator.model.CalculationRequest;
import com.example.calculator.model.CalculationResponse;
import com.example.calculator.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Controller da calculadora - recebe as requisições HTTP
 */
@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    // Endpoint para operações via GET
    @GetMapping("/calculate")
    public CalculationResponse calculate(
            @RequestParam String operation,
            @RequestParam double a,
            @RequestParam double b) {
        
        CalculationRequest request = new CalculationRequest(operation, a, b);
        return calculatorService.calculate(request);
    }

    // Endpoint para operações via POST
    @PostMapping("/calculate")
    public CalculationResponse calculatePost(@RequestBody CalculationRequest request) {
        return calculatorService.calculate(request);
    }
}
