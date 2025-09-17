package com.example.calculator.service;

import com.example.calculator.model.CalculationRequest;
import com.example.calculator.model.CalculationResponse;
import org.springframework.stereotype.Service;

/**
 * Serviço da calculadora - contém a lógica das operações matemáticas
 */
@Service
public class CalculatorService {

    public CalculationResponse calculate(CalculationRequest request) {
        String operation = request.getOperation().toLowerCase();
        double a = request.getA();
        double b = request.getB();
        
        double result = 0;
        String message = "Operação realizada com sucesso";
        
        // Verifica qual operação fazer
        if (operation.equals("add") || operation.equals("+")) {
            result = a + b;
        } else if (operation.equals("subtract") || operation.equals("-")) {
            result = a - b;
        } else if (operation.equals("multiply") || operation.equals("*")) {
            result = a * b;
        } else if (operation.equals("divide") || operation.equals("/")) {
            if (b == 0) {
                return new CalculationResponse(operation, a, b, "Erro: Não é possível dividir por zero");
            }
            result = a / b;
        } else {
            return new CalculationResponse(operation, a, b, "Erro: Operação não reconhecida");
        }
        
        return new CalculationResponse(result, operation, a, b);
    }
}
