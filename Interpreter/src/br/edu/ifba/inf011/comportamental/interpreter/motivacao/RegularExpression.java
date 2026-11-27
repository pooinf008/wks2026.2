package br.edu.ifba.inf011.comportamental.interpreter.motivacao;

import java.util.Set;

/**
 * Classe abstrata RegularExpression da seção Motivação do padrão Interpreter (GoF).
 * Define a interface comum para todas as expressões da gramática de expressões regulares.
 */
public abstract class RegularExpression {

    public abstract Set<Integer> interpret(Context context, int position);

    public boolean matches(String input) {
        Context context = new Context(input);
        return interpret(context, 0).contains(input.length());
    }
}
