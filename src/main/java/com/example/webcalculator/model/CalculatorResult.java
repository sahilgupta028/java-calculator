package main.java.com.example.webcalculator.model;

public class CalculatorResult {
    private double num1;
    private double num2;
    private String operator;
    private double result;

    public CalculatorResult(double num1, double num2, String operator, double result) {
        this.num1 = num1;
        this.num2 = num2;
        this.operator = operator;
        this.result = result;
    }

    // Getters
    public double getNum1() { return num1; }
    public double getNum2() { return num2; }
    public String getOperator() { return operator; }
    public double getResult() { return result; }
}
