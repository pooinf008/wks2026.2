package br.edu.ifba.inf011.comportamental.interpreter.motivacao;

/**
 * Classe de demonstração do cenário da seção Motivação do padrão Interpreter (GoF).
 * Constrói a árvore sintática para a expressão regular:
 * {@code raining & (dogs | cats) *}
 * e testa sua correspondência com diferentes cadeias de entrada.
 */
public class Main {

    public static void main(String[] args) {
        RegularExpression expression = new SequenceExpression(
                new LiteralExpression("raining"),
                new RepetitionExpression(
                        new AlternationExpression(
                                new LiteralExpression("dogs"),
                                new LiteralExpression("cats")
                        )
                )
        );

        String[] inputs = {
                "raining",
                "rainingdogs",
                "rainingcats",
                "rainingdogscats",
                "rainingcatsdogs",
                "rainingbirds",
                "sunny"
        };

        for (String input : inputs) {
            System.out.println("\"" + input + "\" -> " + expression.matches(input));
        }
    }
}
