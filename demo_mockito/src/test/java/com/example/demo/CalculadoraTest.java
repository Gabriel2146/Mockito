package com.example.demo;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.InjectMocks;


public class CalculadoraTest {

    @Mock
    CalculadoraGoogle calculadoraGoogle;
    
    @InjectMocks
    Calculadora calculadora;
    
    
    @BeforeAll
    public void init() {
        MockitoAnnotations.initMocks(this);

        when(calculadoraGoogle.sumar(5,5)).thenReturn(10);
    }

    @Test
    public void testSumaMuestra() {
        int resultado = calculadora.SumaMuestra(5, 5);
        assert(resultado == 10);
    }

}
