package com.github.ricardor211;

import java.util.Scanner;

public class Questao6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float notaP1, notaP2, notaTrabalho;

        System.out.println("Digite as seguintes notas: ");
        System.out.println("Digite nota da prova 1: ");
        notaP1 = scanner.nextFloat();
        scanner.nextLine();

        System.out.println("Digite nota da prova 2: ");
        notaP2 = scanner.nextFloat();
        scanner.nextLine();

        System.out.println("Digite nota do trabalho: ");
        notaTrabalho = scanner.nextFloat();
        scanner.nextLine();

        //Calculando media aritmética
        float soma = notaP1 + notaP2 + notaTrabalho;
        float media = soma/3;

        if(media >= 7) System.out.println("Você foi aprovado!");
        else System.out.println("Reprovado!");

        scanner.close();
    }
}
