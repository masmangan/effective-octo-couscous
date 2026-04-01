package com.example.bee1010;

import java.util.Scanner;

public class Main1010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora1010 calc = new Calculadora1010();
        
        int codigo1 = sc.nextInt();
        int quantidade1 = sc.nextInt();
        double preco1 = sc.nextDouble();
        
        int codigo2 = sc.nextInt();
        int quantidade2 = sc.nextInt();
        double preco2 = sc.nextDouble();
        
        double resultado = calc.calcularTotal(quantidade1, preco1, quantidade2, preco2);
        
        System.out.printf("VALOR A PAGAR: R$ %.2f\n", resultado);
        
        sc.close();
    }
}