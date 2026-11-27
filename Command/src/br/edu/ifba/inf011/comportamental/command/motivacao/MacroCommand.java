package br.edu.ifba.inf011.comportamental.command.motivacao;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe MacroCommand da seção Motivação do padrão Command (GoF).
 * Gerencia uma sequência de comandos e os executa em ordem.
 */
public class MacroCommand extends Command {

    private final List<Command> cmds = new ArrayList<>();

    public void add(Command command) {
        if (command != null) {
            cmds.add(command);
        }
    }

    public void remove(Command command) {
        cmds.remove(command);
    }

    @Override
    public void execute() {
        for (Command cmd : cmds) {
            cmd.execute();
        }
    }
}
