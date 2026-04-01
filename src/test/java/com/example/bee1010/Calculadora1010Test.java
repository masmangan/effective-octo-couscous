package com.example.bee1010;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class Calculadora1010Test {
    
    private Calculadora1010 calculadora;
    
    @BeforeEach
    void setUp() {
        calculadora = new Calculadora1010();
    }
    
    @Test
    void testCasoExemploBeeCrowd() {
        // Exemplo do BeeCrowd: 
        // Entrada: 12 1 5.30  16 2 5.10
        // Saída esperada: 15.50
        double resultado = calculadora.calcularTotal(1, 5.30, 2, 5.10);
        assertEquals(15.50, resultado, 0.001);
    }
    
    @Test
    void testProdutoComQuantidadeZero() {
        double resultado = calculadora.calcularTotal(0, 10.0, 5, 2.0);
        assertEquals(10.0, resultado, 0.001);
    }
    
    @Test
    void testDoisProdutosNormais() {
        double resultado = calculadora.calcularTotal(3, 2.50, 4, 1.75);
        double esperado = (3 * 2.50) + (4 * 1.75); // 7.50 + 7.00 = 14.50
        assertEquals(esperado, resultado, 0.001);
    }
}