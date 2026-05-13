package com.github.ricardor211;

/*
2) Construa um algoritmo utilizando a representação de fluxograma que calcule e informe a
quantidade de gasolina que será preciso colocar no carro e quanto irá custar para o seu dono ir
até a sua fazenda. O usuário deverá informar a distância que será percorrida e o preço do litro
da gasolina. Para o cálculo, sabe-se que o carro faz em média 12 km/litro.
 */

/*
Pegar a distância e o preço do litro da gasolina
Informa a quantidade de gasolina que precisa colonar no carro
O total gasto

 */

import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float valorGasolina;
        float totalGasolina;
        float distanciaPercorrer;
        float totalGasto;


        System.out.println("Digite o valor da gasolina: ");
        valorGasolina = scanner.nextFloat();
        scanner.nextLine();

        System.out.println("Digite a distância a ser percorrida: ");
        distanciaPercorrer = scanner.nextFloat();
        scanner.nextLine();

        //Calculando gasto de gasolina
        totalGasolina = distanciaPercorrer/12;
        totalGasto = totalGasolina * valorGasolina;

        System.out.printf("Quantidade de gasolina necessária: %.2f litros\n", totalGasolina);
        System.out.printf("Para ir até a fazenda será gasto: R$ %.2f\n", totalGasto);

        scanner.close();

    }
}
