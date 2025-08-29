package org.Ex2;

import java.util.Scanner;
public class Idade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade;

        // Laço de repetição para garantir que a idade seja válida
        while (true) {
            System.out.print("Digite a sua idade: ");
            // Verifica se o valor inserido é um número inteiro
            if (scanner.hasNextInt()) {
                idade = scanner.nextInt();

                // Verifica se a idade é válida (positiva)
                if (idade > 0) {
                    break; // Sai do laço se a idade for válida
                } else {
                    System.out.println("Erro: A idade deve ser um número positivo.");
                }
            } else {
                System.out.println("Erro: Por favor, insira um número válido.");
                scanner.next(); // Limpa o buffer do scanner
            }
        }

        // Verifica se a idade permite acesso
        if (idade < 18) {
            System.out.println("Acesso negado.");
        } else {
            System.out.println("Acesso permitido.");
        }

        scanner.close(); // Fecha o scanner
    }
}


