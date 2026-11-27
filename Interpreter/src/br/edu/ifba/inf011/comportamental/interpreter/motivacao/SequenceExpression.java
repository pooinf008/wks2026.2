package br.edu.ifba.inf011.comportamental.interpreter.motivacao;

import java.util.HashSet;
import java.util.Set;

/**
 * Classe SequenceExpression da seção Motivação do padrão Interpreter (GoF).
 * Representa a sequência entre duas subexpressões (expression1 & expression2).
 */
public class SequenceExpression extends RegularExpression {

    private final RegularExpression expression1;
    private final RegularExpression expression2;

    public SequenceExpression(RegularExpression expression1, RegularExpression expression2) {
        this.expression1 = expression1;
        this.expression2 = expression2;
    }

    @Override
    public Set<Integer> interpret(Context context, int position) {
        Set<Integer> result = new HashSet<>();
        for (int nextPos : expression1.interpret(context, position)) {
            result.addAll(expression2.interpret(context, nextPos));
        }
        return result;
    }
}
