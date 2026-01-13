package com.example.demo;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.InjectMocks;



public class CalculadoraTest {

    @Mock
    CalculadoraGoogle calculadoraGoogle;
    
    @InjectMocks
    Calculadora calculadora;
    
    
    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);

        when(calculadoraGoogle.sumar(5,5)).thenReturn(10);
    }

    @Test
    public void testSumaMuestra() {
        int resultado = calculadora.SumaMuestra(5, 5);
        Assertions.assertEquals(10, resultado);
    }

}
