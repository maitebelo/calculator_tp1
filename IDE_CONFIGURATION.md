# Configuração da IDE para Projeto Spring Boot Calculator
## AUTOCONFIGURAÇÃO PURA - ZERO CONFIGURAÇÃO MANUAL

## 🚀 Configurações Essenciais da IDE

### 1. Plugin Spring Boot
- **Status**: ✅ Já vem instalado nas versões recentes do IntelliJ IDEA / Eclipse
- **Funcionalidades**:
  - Auto-complete para anotações Spring
  - Navegação entre beans e dependências
  - Visualização do contexto da aplicação
  - Debugging avançado

### 2. Auto-import Maven
- **Configuração**:
  - IntelliJ: `File > Settings > Build > Build Tools > Maven > Importing`
  - Marcar: "Import Maven projects automatically"
  - Marcar: "Automatically download sources"
  - Marcar: "Automatically download documentation"

### 3. Lombok Plugin (Opcional)
- **Instalação**: 
  - IntelliJ: `File > Settings > Plugins > Search "Lombok" > Install`
  - Eclipse: Adicionar via Marketplace
- **Uso**: Reduz código boilerplate (getters, setters, construtores)

### 4. Live Reload / DevTools
- **Status**: ✅ Autoconfiguração do Spring Boot
- **Funcionalidades**:
  - Reinicialização automática da aplicação
  - Live reload do navegador
  - Cache de classes otimizado
  - **Zero configuração manual necessária**

### 5. REST Client
- **IntelliJ IDEA**: 
  - Usar HTTP Client integrado
  - Criar arquivos `.http` na pasta `src/test/resources`
- **Eclipse**: 
  - Instalar "REST Client" via Marketplace
  - Ou usar Postman/Insomnia externamente

## 📁 Estrutura de Arquivos Recomendada

```
src/
├── main/
│   ├── java/com/example/calculator/
│   │   ├── CalculatorApplication.java
│   │   ├── controller/
│   │   │   ├── CalculatorController.java
│   │   │   └── HealthController.java
│   │   ├── service/
│   │   │   └── CalculatorService.java
│   │   ├── model/
│   │   │   ├── CalculationRequest.java
│   │   │   └── CalculationResponse.java
│   │   └── config/
│   │       └── CalculatorConfig.java
│   └── resources/
│       ├── application.properties
│       └── static/
└── test/
    ├── java/com/example/calculator/
    │   └── CalculatorApplicationTests.java
    └── resources/
        └── calculator-tests.http
```

## 🔧 Configurações de Desenvolvimento

### IntelliJ IDEA
1. **Run Configuration**:
   - `Run > Edit Configurations > + > Spring Boot`
   - Main class: `com.example.calculator.CalculatorApplication`
   - VM options: `-Dspring.profiles.active=dev`

2. **Code Style**:
   - `File > Settings > Editor > Code Style > Java`
   - Usar Google Java Style ou Sun Code Conventions

3. **Live Templates**:
   - `File > Settings > Editor > Live Templates`
   - Adicionar templates para Spring Boot (ex: `@RestController`)

### Eclipse
1. **Spring Boot Dashboard**:
   - `Window > Show View > Other > Spring > Spring Boot Dashboard`
   - Gerenciar aplicações Spring Boot

2. **Maven Integration**:
   - `Window > Preferences > Maven > User Settings`
   - Configurar settings.xml se necessário

## 🧪 Testando a Aplicação

### 1. Executar a Aplicação
```bash
# Via Maven
mvn spring-boot:run

# Via IDE
Run CalculatorApplication.java
```

### 2. Testar Endpoints
Criar arquivo `src/test/resources/calculator-tests.http`:

```http
### Actuator Health (Autoconfiguração Spring Boot)
GET http://localhost:8080/actuator/health

### Actuator Info (Autoconfiguração Spring Boot)
GET http://localhost:8080/actuator/info

### Actuator Metrics (Autoconfiguração Spring Boot)
GET http://localhost:8080/actuator/metrics

### Calculadora - Soma
GET http://localhost:8080/api/calculator/calculate?operation=add&a=5&b=3

### Calculadora - Subtração
GET http://localhost:8080/api/calculator/calculate?operation=subtract&a=10&b=4

### Calculadora - Multiplicação
GET http://localhost:8080/api/calculator/calculate?operation=multiply&a=6&b=7

### Calculadora - Divisão
GET http://localhost:8080/api/calculator/calculate?operation=divide&a=15&b=3

### Calculadora - POST JSON
POST http://localhost:8080/api/calculator/calculate
Content-Type: application/json

{
  "operation": "add",
  "a": 10,
  "b": 20
}

### Calculadora - Potência
POST http://localhost:8080/api/calculator/calculate
Content-Type: application/json

{
  "operation": "power",
  "a": 2,
  "b": 3
}
```

## 📊 Monitoramento e Debugging

### 1. Logs da Aplicação
- **Console**: Logs em tempo real durante desenvolvimento
- **Arquivo**: Configurado para salvar em `logs/` (se configurado)

### 2. Actuator Endpoints
- **Health**: `http://localhost:8080/actuator/health`
- **Info**: `http://localhost:8080/actuator/info`
- **Metrics**: `http://localhost:8080/actuator/metrics`

### 3. Debugging
- **Breakpoints**: Colocar em métodos do service/controller
- **Variable Inspection**: Inspecionar objetos durante execução
- **Step Through**: Executar linha por linha

## 🚨 Troubleshooting

### Problemas Comuns
1. **Porta 8080 ocupada**: Alterar `server.port` no `application.properties`
2. **Dependências não baixadas**: Executar `mvn clean install`
3. **Hot reload não funciona**: Verificar se DevTools está ativo
4. **CORS errors**: Verificar configuração no `CalculatorConfig.java`

### Comandos Úteis
```bash
# Limpar e recompilar
mvn clean compile

# Executar testes
mvn test

# Gerar JAR executável
mvn package

# Executar JAR
java -jar target/calculator-0.0.1-SNAPSHOT.jar
```

## ✅ Checklist de Configuração

- [ ] Plugin Spring Boot instalado e ativo
- [ ] Auto-import Maven configurado
- [ ] Live Reload funcionando
- [ ] REST Client configurado
- [ ] Aplicação iniciando sem erros
- [ ] Endpoints respondendo corretamente
- [ ] Logs aparecendo no console
- [ ] Health checks funcionando
