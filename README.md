# Calculadora REST API

Uma calculadora simples construída com Spring Boot.

## O que faz

Esta aplicação permite fazer operações matemáticas básicas através de uma API REST:
- Soma
- Subtração  
- Multiplicação
- Divisão

## Como executar

1. Certifique-se de ter o Java 17 instalado
2. Execute o comando:
```bash
mvn spring-boot:run
```

3. A aplicação estará disponível em: http://localhost:8080

## Como usar

### Via GET (na URL)
```
http://localhost:8080/api/calculator/calculate?operation=add&a=5&b=3
```

### Via POST (com JSON)
```bash
curl -X POST http://localhost:8080/api/calculator/calculate \
  -H "Content-Type: application/json" \
  -d '{"operation":"add","a":5,"b":3}'
```

## Operações suportadas

- `add` ou `+` - Soma
- `subtract` ou `-` - Subtração
- `multiply` ou `*` - Multiplicação
- `divide` ou `/` - Divisão

## Estrutura do projeto

```
src/main/java/com/example/calculator/
├── CalculatorApplication.java      # Classe principal
├── controller/
│   └── CalculatorController.java  # Recebe as requisições HTTP
├── service/
│   └── CalculatorService.java     # Faz os cálculos
└── model/
    ├── CalculationRequest.java    # Dados de entrada
    └── CalculationResponse.java   # Resultado
```

## Testando

Use o arquivo `src/test/resources/calculator-tests.http` para testar os endpoints diretamente na IDE.