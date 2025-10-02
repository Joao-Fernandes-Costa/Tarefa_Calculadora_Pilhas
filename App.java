package com.exemplopilha;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        System.out.println("### Calculadora de Notação Polonesa ###");
        System.out.println("Instruções: Separe todos os números, operadores e parênteses com espaços.");
        System.out.println("Exemplo Infixa...: ( 10 + 2 ) * 5");
        System.out.println("Exemplo Pós-fixa.: 10 2 + 5 *");
        System.out.println("Exemplo Pré-fixa.: * + 10 2 5");
        System.out.println("----------------------------------------------");

        System.out.print("Digite a expressão matemática: ");
        String expressao = scanner.nextLine();

        System.out.println("\nEm qual notação a expressão foi inserida?");
        System.out.println("1 - Infixa");
        System.out.println("2 - Pós-fixa");
        System.out.println("3 - Pré-fixa");
        System.out.print("Escolha uma opção (1-3): ");
        int opcao = scanner.nextInt();

        String infixa = "";
        String posfixa = "";
        String prefixa = "";
        double resultado = 0;

        try {
            switch (opcao) {
                case 1: // Entrada é Infixa
                    infixa = expressao;
                    posfixa = calculadora.infixaParaPosfixa(infixa);
                    prefixa = calculadora.infixaParaPrefixa(infixa);
                    break;
                
                case 2: // Entrada é Pós-fixa
                    posfixa = expressao;
                    // Para obter os outros, primeiro convertemos para infixa
                    infixa = calculadora.postfixToInfix(posfixa);
                    // E a partir da infixa, geramos a pré-fixa
                    prefixa = calculadora.infixaParaPrefixa(infixa);
                    break;

                case 3: // Entrada é Pré-fixa
                    prefixa = expressao;
                    // Para obter os outros, primeiro convertemos para infixa
                    infixa = calculadora.prefixToInfix(prefixa);
                    // E a partir da infixa, geramos a pós-fixa
                    posfixa = calculadora.infixaParaPosfixa(infixa);
                    break;

                default:
                    System.out.println("Opção inválida. O programa será encerrado.");
                    scanner.close();
                    return;
            }

            // O cálculo é sempre feito usando a notação pós-fixa por ser mais direta
            resultado = calculadora.calcularPosfixa(posfixa);

            System.out.println("\n--- Resultados ---");
            System.out.printf("Resultado do Cálculo: %.2f\n\n", resultado);

            System.out.println("Expressão em Notação Infixa....: " + infixa);
            System.out.println("Expressão em Notação Pós-fixa..: " + posfixa);
            System.out.println("Expressão em Notação Pré-fixa..: " + prefixa);

        } catch (Exception e) {
            System.err.println("\nErro ao processar a expressão: " + e.getMessage());
            System.err.println("Por favor, verifique se a expressão está formatada corretamente e com espaços.");
        } finally {
            scanner.close();
        }
    }
}