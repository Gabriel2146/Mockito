package com.example.demo;

public class Calculadora {
    CalculadoraGoogle calculadoraGoogle;

    public int SumaMuestra(int a, int b) {
        int resultado = calculadoraGoogle.sumar(a, b);
        return resultado;
    }
}
