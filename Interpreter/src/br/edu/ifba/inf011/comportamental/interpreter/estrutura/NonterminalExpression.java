package br.edu.ifba.inf011.comportamental.interpreter.estrutura;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe NonterminalExpression da seção Estrutura do padrão Interpreter (GoF).
 * Mantém referências para subexpressões do tipo AbstractExpression (R1..Rn)
 * e implementa interpret recursivamente sobre cada uma delas.
 */
public class NonterminalExpression implements AbstractExpression {

    private final String ruleName;
    private final List<AbstractExpression> expressions = new ArrayList<>();

    public NonterminalExpression(String ruleName, AbstractExpression... expressions) {
        this.ruleName = ruleName;
        Collections.addAll(this.expressions, expressions);
    }

    public void add(AbstractExpression expression) {
        expressions.add(expression);
    }

    @Override
    public void interpret(Context context) {
        System.out.println("Interpretando expressão não-terminal: " + ruleName);
        for (AbstractExpression expression : expressions) {
            expression.interpret(context);
        }
    }
}
