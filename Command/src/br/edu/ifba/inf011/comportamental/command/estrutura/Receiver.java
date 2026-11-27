package br.edu.ifba.inf011.comportamental.command.estrutura;

/**
 * Classe Receiver da seção Estrutura do padrão Command (GoF).
 * Sabe como executar as operações associadas à realização de uma solicitação.
 */
public class Receiver {

    public void action() {
        System.out.println("Receiver: executando action().");
    }
}
