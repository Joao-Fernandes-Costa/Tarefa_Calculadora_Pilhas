package com.exemplopilha;

import java.util.Stack;

/**
 * Contém a lógica para conversão entre notações (infixa, pré-fixa, pós-fixa)
 * e avaliação de expressões matemáticas.
 */
public class Calculadora {

    /**
     * Define a precedência dos operadores matemáticos.
     */
    private int getPrecedencia(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
        }
        return -1;
    }

    /**
     * Converte uma expressão da notação Infixa para a Pós-fixa.
     */
    public String infixaParaPosfixa(String expressaoInfixa) {
        StringBuilder resultado = new StringBuilder();
        Stack<Character> pilha = new Stack<>();

        for (String token : expressaoInfixa.split("\\s+")) {
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                resultado.append(token).append(" ");
            } else if (token.equals("(")) {
                pilha.push('(');
            } else if (token.equals(")")) {
                while (!pilha.isEmpty() && pilha.peek() != '(') {
                    resultado.append(pilha.pop()).append(" ");
                }
                pilha.pop();
            } else {
                char op = token.charAt(0);
                while (!pilha.isEmpty() && getPrecedencia(op) <= getPrecedencia(pilha.peek())) {
                    resultado.append(pilha.pop()).append(" ");
                }
                pilha.push(op);
            }
        }

        while (!pilha.isEmpty()) {
            resultado.append(pilha.pop()).append(" ");
        }

        return resultado.toString().trim();
    }
    
    /**
     * Converte uma expressão da notação Infixa para a Pré-fixa.
     */
    public String infixaParaPrefixa(String expressaoInfixa) {
        StringBuilder expressaoInvertida = new StringBuilder();
        String[] tokens = expressaoInfixa.split("\\s+");
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            if (token.equals("(")) {
                expressaoInvertida.append(") ");
            } else if (token.equals(")")) {
                expressaoInvertida.append("( ");
            } else {
                expressaoInvertida.append(token).append(" ");
            }
        }

        String posfixaInvertida = infixaParaPosfixa(expressaoInvertida.toString().trim());

        StringBuilder prefixaFinal = new StringBuilder();
        String[] tokensPosfixos = posfixaInvertida.split("\\s+");
        for (int i = tokensPosfixos.length - 1; i >= 0; i--) {
            prefixaFinal.append(tokensPosfixos[i]).append(" ");
        }

        return prefixaFinal.toString().trim();
    }

    /**
     * NOVO: Converte uma expressão Pós-fixa para Infixa.
     */
    public String postfixToInfix(String expressaoPosfixa) {
        Stack<String> pilha = new Stack<>();
        String[] tokens = expressaoPosfixa.split("\\s+");

        for (String token : tokens) {
            if (token.matches("-?\\d+(\\.\\d+)?")) { // Se for número
                pilha.push(token);
            } else { // Se for operador
                String val2 = pilha.pop();
                String val1 = pilha.pop();
                String subExpressao = "( " + val1 + " " + token + " " + val2 + " )";
                pilha.push(subExpressao);
            }
        }
        return pilha.pop();
    }

    /**
     * NOVO: Converte uma expressão Pré-fixa para Infixa.
     */
    public String prefixToInfix(String expressaoPrefixa) {
        Stack<String> pilha = new Stack<>();
        String[] tokens = expressaoPrefixa.split("\\s+");

        // Lê a expressão de trás para frente
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            if (token.matches("-?\\d+(\\.\\d+)?")) { // Se for número
                pilha.push(token);
            } else { // Se for operador
                String val1 = pilha.pop();
                String val2 = pilha.pop();
                String subExpressao = "( " + val1 + " " + token + " " + val2 + " )";
                pilha.push(subExpressao);
            }
        }
        return pilha.pop();
    }

    /**
     * Calcula o resultado de uma expressão em Pós-fixa.
     */
    public double calcularPosfixa(String expressaoPosfixa) {
        Stack<Double> pilha = new Stack<>();
        String[] tokens = expressaoPosfixa.split("\\s+");

        for (String token : tokens) {
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                pilha.push(Double.parseDouble(token));
            } else {
                double val2 = pilha.pop();
                double val1 = pilha.pop();

                switch (token) {
                    case "+":
                        pilha.push(val1 + val2);
                        break;
                    case "-":
                        pilha.push(val1 - val2);
                        break;
                    case "*":
                        pilha.push(val1 * val2);
                        break;
                    case "/":
                        if (val2 == 0) throw new UnsupportedOperationException("Divisão por zero não é permitida.");
                        pilha.push(val1 / val2);
                        break;
                }
            }
        }
        return pilha.pop();
    }
}