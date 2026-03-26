# Calculadora MVC - Spring Boot

Projeto organizado em padrão MVC, com tratamento de exceções.

## Estrutura

- `controller` -> recebe as requisições
- `service` -> contém as regras de negócio
- `exception` -> trata os erros da aplicação
- `util` -> conversão e validação de números

## Funcionalidades

1. Soma
2. Subtração
3. Multiplicação
4. Divisão
5. Raiz quadrada
6. Raiz cúbica
7. Potência
8. Conversão para binário
9. Potência de 10
10. Fatorial
11. PI

## Como executar

```bash
mvn spring-boot:run
```

Ou rode a classe:

`CalculadoraMvcApplication.java`

## Exemplos de endpoints

- `http://localhost:8080/math/soma/10/5`
- `http://localhost:8080/math/subtracao/10/5`
- `http://localhost:8080/math/multiplicacao/10/5`
- `http://localhost:8080/math/divisao/10/5`
- `http://localhost:8080/math/raizquadrada/25`
- `http://localhost:8080/math/raizcubica/8`
- `http://localhost:8080/math/potencia/2/3`
- `http://localhost:8080/math/binario/13`
- `http://localhost:8080/math/potenciade10/3`
- `http://localhost:8080/math/fatorial/5`
- `http://localhost:8080/math/pi`
