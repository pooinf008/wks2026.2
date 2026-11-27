package br.edu.ifba.inf011.comportamental.interpreter.estrutura;

/**
 * Classe TerminalExpression da seção Estrutura do padrão Interpreter (GoF).
 * Implementa uma operação interpret associada a símbolos terminais da gramática.
 */
public class TerminalExpression implements AbstractExpression {

    private final String symbol;

    public TerminalExpression(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public void interpret(Context context) {
        Object value = context.lookup(symbol);
        System.out.println("Interpretando símbolo terminal '" + symbol + "' -> " + value);
    }
}
