package br.edu.ifba.inf011.comportamental.interpreter.estrutura;

/**
 * Classe Client da seção Estrutura do padrão Interpreter (GoF).
 * Constrói a árvore sintática abstrata composta por instâncias de
 * NonterminalExpression e TerminalExpression e invoca interpret(Context).
 */
public class Client {

    public static void main(String[] args) {
        Context context = new Context();
        context.assign("x", 10);
        context.assign("y", 20);

        AbstractExpression terminalX = new TerminalExpression("x");
        AbstractExpression terminalY = new TerminalExpression("y");
        AbstractExpression root = new NonterminalExpression("ExpressaoComposta", terminalX, terminalY);

        root.interpret(context);
    }
}
