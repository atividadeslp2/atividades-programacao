package com.github.ricardor211;

import java.util.Scanner;

public class Questao11 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float numUm, numDois, somaNums;

        System.out.println("Digite o valor do primeiro número: ");
        numUm = scanner.nextFloat();
        scanner.nextLine();

        System.out.println("Digite o valor do segundo número: ");
        numDois = scanner.nextFloat();
        scanner.nextLine();

        somaNums = numUm + numDois;

        if(somaNums >= 10) {
            somaNums += 5;
        } else {
            somaNums = 7 - somaNums;
        }

        System.out.printf("O valor final corresponde a: %.2f", somaNums);

        scanner.close();
    }
}
