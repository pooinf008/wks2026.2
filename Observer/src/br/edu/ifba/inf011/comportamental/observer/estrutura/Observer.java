package br.edu.ifba.inf011.comportamental.observer.estrutura;

/**
 * Participante: Observer (Observador)
 *
 * Conforme o GoF (seção Estrutura e Participantes):
 * - Define uma interface de atualização para objetos que devem ser notificados
 *   de mudanças em um Subject.
 */
public interface Observer {

    /**
     * Chamado pelo Subject quando seu estado é alterado.
     */
    void update();
}
