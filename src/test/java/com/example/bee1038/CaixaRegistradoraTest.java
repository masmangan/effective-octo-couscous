package com.example.bee1038;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CaixaRegistradoraTest {
    @Test
    @DisplayName("Calcular valor total para escolha 3 e quantidade 2")
    void calcularValorTotalTresDois() {
        CaixaRegistradora caixa = new CaixaRegistradora();
        assertEquals(10.0, caixa.calcularValorTotal(3, 2), "3 e 2 deve retornar 10.0");
    }

    @Test
    @DisplayName("Calcular valor total para escolha 4 e quantidade 3")
    void calcularValorTotalQuatroTres() {
        CaixaRegistradora caixa = new CaixaRegistradora();
        assertEquals(6.0, caixa.calcularValorTotal(4, 3), "4 e 3 deve retornar 6.0");
    }

    @Test
    @DisplayName("Calcular valor total para escolha 2 e quantidade 3")
    void calcularValorTotalDoisTres() {
        CaixaRegistradora caixa = new CaixaRegistradora();
        assertEquals(13.50, caixa.calcularValorTotal(2, 3), "2 e 3 deve retornar 13.50");
    }

    //Teste Extra
    @Test
    @DisplayName("Calcular valor total para escolha inválida")
    void calcularValorTotalEscolhaInvalida() {
        CaixaRegistradora caixa = new CaixaRegistradora();
        assertEquals(0.0, caixa.calcularValorTotal(0, 2), "Escolha inválida deve retornar 0.0");
    }

}
