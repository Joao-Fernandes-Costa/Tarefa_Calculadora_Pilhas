

import java.util.Stack;

/**
 * Contém a lógica para conversão entre notações (infixa, pré-fixa, pós-fixa)
 * e avaliação de expressões matemáticas.
 */
public class Calculadora {

    /**
     * Define a precedência dos operadores matemáticos.
     * Operadores com maior valor têm maior precedência.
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
     * Converte uma expressão da notação Infixa para a Pós-fixa (Notação Polonesa Reversa).
     * Utiliza o algoritmo Shunting-yard.
     *
     * @param expressaoInfixa A expressão em formato infixo.
     * @return A expressão convertida para o formato pós-fixo.
     */
    public String infixaParaPosfixa(String expressaoInfixa) {
        StringBuilder resultado = new StringBuilder();
        Stack<Character> pilha = new Stack<>();

        for (String token : expressaoInfixa.split("\\s+")) {
            if (token.matches("-?\\d+(\\.\\d+)?")) { // Verifica se é um número (operando)
                resultado.append(token).append(" ");
            } else if (token.equals("(")) {
                pilha.push('(');
            } else if (token.equals(")")) {
                while (!pilha.isEmpty() && pilha.peek() != '(') {
                    resultado.append(pilha.pop()).append(" ");
                }
                pilha.pop(); // Remove o '(' da pilha
            } else { // É um operador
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
     * O método inverte a expressão, converte para pós-fixa e inverte o resultado.
     *
     * @param expressaoInfixa A expressão em formato infixo.
     * @return A expressão convertida para o formato pré-fixo.
     */
    public String infixaParaPrefixa(String expressaoInfixa) {
        // 1. Inverte a expressão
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

        // 2. Converte a "nova" expressão infixa para pós-fixa
        String posfixaInvertida = infixaParaPosfixa(expressaoInvertida.toString().trim());

        // 3. Inverte o resultado da pós-fixa para obter a pré-fixa
        StringBuilder prefixaFinal = new StringBuilder();
        String[] tokensPosfixos = posfixaInvertida.split("\\s+");
        for (int i = tokensPosfixos.length - 1; i >= 0; i--) {
            prefixaFinal.append(tokensPosfixos[i]).append(" ");
        }

        return prefixaFinal.toString().trim();
    }

    /**
     * Calcula o resultado de uma expressão em Pós-fixa.
     * Utiliza uma pilha para armazenar os operandos.
     *
     * @param expressaoPosfixa A expressão no formato pós-fixo.
     * @return O resultado numérico do cálculo.
     */
    public double calcularPosfixa(String expressaoPosfixa) {
        Stack<Double> pilha = new Stack<>();
        String[] tokens = expressaoPosfixa.split("\\s+");

        for (String token : tokens) {
            if (token.matches("-?\\d+(\\.\\d+)?")) { // Se for número
                pilha.push(Double.parseDouble(token));
            } else { // Se for operador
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