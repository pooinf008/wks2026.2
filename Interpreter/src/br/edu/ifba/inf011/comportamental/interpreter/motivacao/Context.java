package br.edu.ifba.inf011.comportamental.interpreter.motivacao;

/**
 * Classe Context da seção Motivação do padrão Interpreter (GoF).
 * Armazena a cadeia de entrada sobre a qual a expressão regular será avaliada.
 */
public class Context {

    private final String input;

    public Context(String input) {
        this.input = input;
    }

    public String getInput() {
        return input;
    }
}
