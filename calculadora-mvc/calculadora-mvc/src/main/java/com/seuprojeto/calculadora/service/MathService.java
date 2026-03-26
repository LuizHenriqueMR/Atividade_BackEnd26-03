package com.seuprojeto.calculadora.service;

import com.seuprojeto.calculadora.exception.UnsupportedMathOperationException;
import com.seuprojeto.calculadora.util.NumberConverter;
import org.springframework.stereotype.Service;

@Service
public class MathService {

    public double soma(String n1, String n2) {
        return NumberConverter.toDouble(n1) + NumberConverter.toDouble(n2);
    }

    public double subtracao(String n1, String n2) {
        return NumberConverter.toDouble(n1) - NumberConverter.toDouble(n2);
    }

    public double multiplicacao(String n1, String n2) {
        return NumberConverter.toDouble(n1) * NumberConverter.toDouble(n2);
    }

    public double divisao(String n1, String n2) {
        double numero1 = NumberConverter.toDouble(n1);
        double numero2 = NumberConverter.toDouble(n2);

        if (numero2 == 0) {
            throw new UnsupportedMathOperationException("Divisão por zero não é permitida.");
        }

        return numero1 / numero2;
    }

    public double raizQuadrada(String n) {
        double numero = NumberConverter.toDouble(n);

        if (numero < 0) {
            throw new UnsupportedMathOperationException("Não existe raiz quadrada real de número negativo.");
        }

        return Math.sqrt(numero);
    }

    public double raizCubica(String n) {
        return Math.cbrt(NumberConverter.toDouble(n));
    }

    public double potencia(String base, String expoente) {
        return Math.pow(NumberConverter.toDouble(base), NumberConverter.toDouble(expoente));
    }

    public String binario(String n) {
        int numero = NumberConverter.toInt(n);

        if (numero < 0) {
            throw new UnsupportedMathOperationException("Para conversão binária, informe um número inteiro não negativo.");
        }

        return Integer.toBinaryString(numero);
    }

    public double potenciaDe10(String expoente) {
        return Math.pow(10, NumberConverter.toDouble(expoente));
    }

    public long fatorial(String n) {
        int numero = NumberConverter.toInt(n);

        if (numero < 0) {
            throw new UnsupportedMathOperationException("Não existe fatorial de número negativo.");
        }

        long resultado = 1;
        for (int i = 1; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public double pi() {
        return Math.PI;
    }
}
