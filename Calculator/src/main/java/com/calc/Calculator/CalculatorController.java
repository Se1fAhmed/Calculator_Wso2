package com.calc.Calculator;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {
    record CalculationResponse(String operation, double a, double b, double result) {}

    @GetMapping("/add")
    public CalculationResponse add(@RequestParam double a, @RequestParam double b) { 
        return new CalculationResponse("add", a, b, a + b);
    }

    @GetMapping("/subtract")
    public CalculationResponse  subtract(@RequestParam double a, @RequestParam double b) {
        return new CalculationResponse("subtract", a, b, a - b);
    }

    @GetMapping("/multiply")
    public CalculationResponse  multiply(@RequestParam double a, @RequestParam double b) {
        return new CalculationResponse("multiply", a, b, a * b);
    }

    @GetMapping("/divide")
    public CalculationResponse  divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) throw new IllegalArgumentException("Cannot divide by zero");
        return new CalculationResponse("divide", a, b, a / b);
    }
}
