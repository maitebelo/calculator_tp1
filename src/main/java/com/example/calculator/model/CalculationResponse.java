package com.example.calculator.model;

/**
 * Classe simples para retornar o resultado da calculadora
 */
public class CalculationResponse {
    
    private double result;
    private String operation;
    private double a;
    private double b;
    private String message;

    // Construtor vazio
    public CalculationResponse() {}

    // Construtor para resultado
    public CalculationResponse(double result, String operation, double a, double b) {
        this.result = result;
        this.operation = operation;
        this.a = a;
        this.b = b;
        this.message = "Operação realizada com sucesso";
    }

    // Construtor para erro
    public CalculationResponse(String operation, double a, double b, String errorMessage) {
        this.operation = operation;
        this.a = a;
        this.b = b;
        this.message = errorMessage;
        this.result = 0;
    }

    // Getters e Setters (necessários para o Spring Boot)
    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }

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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
