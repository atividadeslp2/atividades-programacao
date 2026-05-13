package com.github.ricardor211;

import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite às horas trabalhadas no mês pelo operário: ");
        int resposta = scanner.nextInt();

        //20 reais por hora
        int totalGanho = resposta * 20;

        System.out.printf("O salário do operário corresponde a: %d reais.", totalGanho);

        scanner.close();
    }
}
