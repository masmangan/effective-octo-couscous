package com.example.bee1038;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int codigo = scanner.nextInt();
            int quantidade = scanner.nextInt();

            CaixaRegistradora caixa = new CaixaRegistradora();
            
            double valorTotal = caixa.calcularValorTotal(codigo, quantidade);

            System.out.printf("Total: R$ %.2f%n", valorTotal);
        }

        scanner.close();
    }
}
