package com.mycompany.simuladojava;

import java.util.Scanner;

public class SimuladoJava {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] nome = new String[10];
        int[] idade = new int[10];
        String[] genero = new String[10];
        String[] email = new String[10];
        String[] telefone = new String[10];

        int i = 0;
        int opcao = 1;

        while (opcao == 1) {

            System.out.print("Nome: ");
            nome[i] = scanner.nextLine();

            System.out.print("Idade: ");
            idade[i] = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Genero: ");
            genero[i] = scanner.nextLine();

            System.out.print("Email: ");
            email[i] = scanner.nextLine();

            System.out.print("Telefone: ");
            telefone[i] = scanner.nextLine();

            i++;

            System.out.print("1 continuar / 2 parar: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
        }

        for (int j = 0; j < i; j++) {
            System.out.println("Nome: " + nome[j]);
            System.out.println("Idade: " + idade[j]);
            System.out.println("Genero: " + genero[j]);
            System.out.println("Email: " + email[j]);
            System.out.println("Telefone: " + telefone[j]);
        }

        scanner.close();
    }
}


