package br.edu.ifba.inf011.comportamental.interpreter.motivacao;

import java.util.HashSet;
import java.util.Set;

/**
 * Classe LiteralExpression da seção Motivação do padrão Interpreter (GoF).
 * Representa uma expressão terminal que casa uma sequência literal de caracteres.
 */
public class LiteralExpression extends RegularExpression {

    private final String literal;

    public LiteralExpression(String literal) {
        this.literal = literal;
    }

    @Override
    public Set<Integer> interpret(Context context, int position) {
        Set<Integer> result = new HashSet<>();
        String input = context.getInput();
        if (input.startsWith(literal, position)) {
            result.add(position + literal.length());
        }
        return result;
    }
}
