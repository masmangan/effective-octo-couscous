package com.example.bee1038;

public class CaixaRegistradora {
    
    public double calcularValorTotal(double escolha, int quantidade) {
        try {
            double[] valores = {4.00, 4.50, 5.00, 2.00, 1.50};
            return valores[(int) escolha - 1] * quantidade;   
        } catch (Exception e) {
            System.out.println("Escolha inválida: " + escolha);
        }
        return 0.0;
    }

}
