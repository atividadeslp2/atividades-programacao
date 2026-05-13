package com.github.ricardor211;

import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float temperaturaTerm;

        System.out.println("Digite a temperatura informada no termômetro em graus: ");
        temperaturaTerm = scanner.nextFloat();
        scanner.nextLine();

        if (temperaturaTerm > 37) System.out.println("Você infelizmente está com febre");
        else System.out.println("Você não está com febre");

        scanner.close();
    }
}
