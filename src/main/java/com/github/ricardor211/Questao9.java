package com.github.ricardor211;

import java.util.Scanner;

public class Questao9 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float valorHoraAula, numHorasTrabalhadas, percentDes;

        System.out.println("Digite o valor da hora de aula: ");
        valorHoraAula = scanner.nextFloat();
        scanner.nextLine();

        System.out.println("Digite a quantia de horas trabalhadas no mês: ");
        numHorasTrabalhadas = scanner.nextFloat();
        scanner.nextLine();

        System.out.println("Digite o percentual do desconto do inss: ");
        percentDes = scanner.nextFloat();
        scanner.nextLine();

        //Transformando de percentual pra decimal
        percentDes /= 100;

        //Calculo salario bruto
        float salarioBruto = valorHoraAula * numHorasTrabalhadas;

        //Aplicando desconto
        float valorDesconto = salarioBruto * percentDes;

        //Salario líquido
        float salarioLiquido = salarioBruto - valorDesconto;

        System.out.printf("O valor do salário líquido corresponde a: %.2f reais", salarioLiquido);


        scanner.close();
    }

}
