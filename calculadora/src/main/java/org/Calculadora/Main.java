package org.Calculadora;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário os dois números inteiros
        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();

        // Solicita ao usuário a operação aritmética
        System.out.print("Digite a operação (+, -, *, /): ");
        char operacao = scanner.next().charAt(0);

        // Variável para armazenar o resultado
        double resultado = 0;

        // Verificação da operação e cálculo do resultado
        switch (operacao) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                // Verifica se o divisor é zero
                if (num2 == 0) {
                    System.out.println("Erro: Não é possível dividir por zero.");
                    return;  // Encerra o programa caso ocorra divisão por zero
                }
                resultado = (double) num1 / num2;
                break;
            default:
                System.out.println("Erro: Operação inválida.");
                return;  // Encerra o programa caso a operação seja inválida
        }

        // Exibe o resultado
        System.out.println("Resultado: " + resultado);
    }
}

