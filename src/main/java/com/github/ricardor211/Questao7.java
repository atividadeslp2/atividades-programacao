package com.github.ricardor211;

import java.util.Scanner;

public class Questao7 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float peso, altura;

        System.out.print("Digite sua altura em metros: ");
        altura = scanner.nextFloat();
        scanner.nextLine();

        System.out.print("\nDigite sua massa em kg: ");
        peso = scanner.nextFloat();
        scanner.nextLine();

        float imc = peso / (altura * altura);

        if (imc > 30) System.out.println("Você está obeso");
        else System.out.println("Você ainda não está obeso");

        scanner.close();
    }
}
