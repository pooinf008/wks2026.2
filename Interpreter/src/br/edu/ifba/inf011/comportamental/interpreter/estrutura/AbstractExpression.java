package br.edu.ifba.inf011.comportamental.interpreter.estrutura;

/**
 * Interface AbstractExpression da seção Estrutura do padrão Interpreter (GoF).
 * Declara uma operação interpret abstrata que é comum a todos os nós
 * na árvore sintática abstrata.
 */
public interface AbstractExpression {
    void interpret(Context context);
}
