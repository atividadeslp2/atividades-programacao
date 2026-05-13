package com.github.ricardor211;

import java.util.Scanner;

public class Questao5 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float numeroUm, numeroDois;
        float maiorNumero;

        System.out.println("Digite dois números: ");
        numeroUm = scanner.nextFloat();
        scanner.nextLine();
        numeroDois = scanner.nextFloat();
        scanner.nextLine();

        if(numeroUm > numeroDois) maiorNumero = numeroUm;
        else maiorNumero = numeroDois;

        System.out.printf("O maior numéro é o: %.2f", maiorNumero);

        scanner.close();
    }

}
