package com.seuprojeto.calculadora.util;

import com.seuprojeto.calculadora.exception.UnsupportedMathOperationException;

public class NumberConverter {

    private NumberConverter() {
    }

    public static double toDouble(String value) {
        if (!isNumeric(value)) {
            throw new UnsupportedMathOperationException("Por favor, informe um valor numérico válido.");
        }
        return Double.parseDouble(value.replace(",", "."));
    }

    public static int toInt(String value) {
        if (!isNumeric(value)) {
            throw new UnsupportedMathOperationException("Por favor, informe um valor numérico inteiro válido.");
        }

        double number = Double.parseDouble(value.replace(",", "."));
        if (number % 1 != 0) {
            throw new UnsupportedMathOperationException("O valor informado precisa ser um número inteiro.");
        }

        return (int) number;
    }

    public static boolean isNumeric(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }

        String normalized = value.replace(",", ".");
        return normalized.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
