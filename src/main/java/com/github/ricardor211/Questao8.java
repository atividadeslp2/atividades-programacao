package com.github.ricardor211;

import java.util.Scanner;

public class Questao8 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float raio, area;

        System.out.println("Digite o valor do raio do circulo: ");
        raio = scanner.nextFloat();
        scanner.nextLine();

        area = raio * raio * 3.14f;

        System.out.printf("O valor da área corresponde à: %.2f", area);

        scanner.close();
    }
}
