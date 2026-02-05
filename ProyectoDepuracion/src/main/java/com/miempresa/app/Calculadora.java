package com.miempresa.app;

public class Calculadora {

    // División segura: lanza ArithmeticException si b es 0
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }

    // Suma de 1 hasta numero
    public int sumaHasta(int numero) {
        int suma = 0;
        for (int i = 1; i <= numero; i++) {
            suma += i;
        }
        return suma;
    }
}
