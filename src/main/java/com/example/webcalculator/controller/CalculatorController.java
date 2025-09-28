package main.java.com.example.webcalculator.controller;

import main.java.com.example.webcalculator.model.CalculatorResult;
import main.java.com.example.webcalculator.service.CalculatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/calculate")
    public CalculatorResult calculate(
            @RequestParam double num1,
            @RequestParam double num2,
            @RequestParam String operator
    ) {
        double result = calculatorService.calculate(num1, num2, operator);
        return new CalculatorResult(num1, num2, operator, result);
    }
}
