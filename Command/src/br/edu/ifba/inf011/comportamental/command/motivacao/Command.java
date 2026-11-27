package br.edu.ifba.inf011.comportamental.command.motivacao;

/**
 * Classe abstrata Command da seção Motivação do padrão Command (GoF).
 * Declara a interface comum para execução de solicitações disparadas por objetos da UI (ex: MenuItem).
 */
public abstract class Command {

    public abstract void execute();
}
