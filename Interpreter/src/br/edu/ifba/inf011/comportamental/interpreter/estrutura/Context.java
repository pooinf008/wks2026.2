package br.edu.ifba.inf011.comportamental.interpreter.estrutura;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe Context da seção Estrutura do padrão Interpreter (GoF).
 * Contém informações globais para o interpretador durante a interpretação
 * da árvore sintática abstrata.
 */
public class Context {

    private final Map<String, Object> variables = new HashMap<>();

    public void assign(String name, Object value) {
        variables.put(name, value);
    }

    public Object lookup(String name) {
        return variables.get(name);
    }
}
