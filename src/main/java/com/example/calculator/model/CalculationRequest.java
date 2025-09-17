package com.example.calculator.model;

/**
 * Classe simples para receber dados da calculadora
 */
public class CalculationRequest {
    
    private String operation;
    private double a;
    private double b;

    // Construtor padrão (para deserialização JSON)
    public CalculationRequest() {}

    // Construtor com parâmetros
    public CalculationRequest(String operation, double a, double b) {
        this.operation = operation;
        this.a = a;
        this.b = b;
    }

    // Getters e Setters
    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    @Override
    public String toString() {
        return "CalculationRequest{" +
                "operation='" + operation + '\'' +
                ", a=" + a +
                ", b=" + b +
                '}';
    }
}
