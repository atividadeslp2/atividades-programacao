package com.github.ricardor211;

import java.util.Scanner;

public class Questao3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int idade;

        System.out.println("Digite sua idade: ");
        idade = scanner.nextInt();
        scanner.nextLine();

        if(idade >= 18) System.out.println("Você já pode tirar carteira de motorista!");
        else System.out.println("Ainda não pode tirar carteira de motorista.");

        scanner.close();
    }
}
