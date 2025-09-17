package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Pessoa;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.print("Quantas pessoas serao digitadas? ");
        n = sc.nextInt();

        Pessoa[] pessoas = new Pessoa[n];

        for (int i = 0; i < pessoas.length; i++) {
            System.out.println("\nDados da " + (i + 1) + "ª pessoa:");

            sc.nextLine();

            System.out.print("Nome: ");
            String name = sc.nextLine();

            System.out.print("Idade: ");
            int idade = sc.nextInt();

            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            pessoas[i] = new Pessoa(name, idade, altura);
        }

        double alturaTotal = 0;
        int countMenores = 0;

        for (int i = 0; i < pessoas.length; i++) {
            alturaTotal += pessoas[i].getAltura();
            if (pessoas[i].getIdade() < 16) {
                countMenores++;
            }
        }

        double alturaMedia = alturaTotal / pessoas.length;
        double porcentagem = (double) countMenores / pessoas.length * 100;

        System.out.printf("\nAltura média: %.2f%n", alturaMedia);
        System.out.printf("Pessoas com menos de 16 anos: %.2f%%\n", porcentagem);
        System.out.println("\nNomes:");
        for (int i = 0; i < pessoas.length; i++) {
            if (pessoas[i].getIdade() < 16) {
                System.out.printf("%s\n", pessoas[i].getName());
            }
        }
        sc.close();
    }
}
