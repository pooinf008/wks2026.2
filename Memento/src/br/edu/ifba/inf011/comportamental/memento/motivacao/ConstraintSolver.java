package br.edu.ifba.inf011.comportamental.memento.motivacao;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Participante Originator na seção Motivação do GoF ({@code ConstraintSolver}).
 *
 * <p>Gerencia restrições de conectividade entre objetos {@link Graphic} em um editor gráfico.
 * Quando um objeto conectado é movido, {@link #solve()} ajusta automaticamente os objetos
 * dependentes para manter a restrição satisfeita. Por implementar {@link #createMemento()} e
 * {@link #setMemento(ConstraintSolverMemento)}, permite que comandos como {@link MoveCommand}
 * desfaçam alterações sem conhecer a representação interna das restrições.</p>
 */
public class ConstraintSolver {

    private record Constraint(Graphic startConnection, Graphic endConnection, Point offset) {
    }

    private static ConstraintSolver instance;

    private final List<Constraint> constraints = new ArrayList<>();

    private ConstraintSolver() {
    }

    public static ConstraintSolver instance() {
        if (instance == null) {
            instance = new ConstraintSolver();
        }
        return instance;
    }

    /**
     * Registra uma restrição de conectividade entre dois objetos gráficos, mantendo o deslocamento
     * relativo atual entre {@code startConnection} e {@code endConnection}.
     */
    public void addConstraint(Graphic startConnection, Graphic endConnection) {
        Point offset = new Point(
                endConnection.getPosition().x() - startConnection.getPosition().x(),
                endConnection.getPosition().y() - startConnection.getPosition().y());
        constraints.add(new Constraint(startConnection, endConnection, offset));
    }

    /**
     * Remove uma restrição de conectividade previamente registrada.
     */
    public void removeConstraint(Graphic startConnection, Graphic endConnection) {
        constraints.removeIf(c ->
                c.startConnection().equals(startConnection) && c.endConnection().equals(endConnection));
    }

    /**
     * Resolve todas as restrições de conectividade, reposicionando os objetos conectados.
     */
    public void solve() {
        for (Constraint constraint : constraints) {
            Point expectedEndPosition = constraint.startConnection().getPosition().translate(constraint.offset());
            constraint.endConnection().setPosition(expectedEndPosition);
        }
    }

    /**
     * Cria um {@link ConstraintSolverMemento} contendo o estado atual do resolvedor.
     */
    public ConstraintSolverMemento createMemento() {
        Map<Graphic, Point> snapshot = new LinkedHashMap<>();
        for (Constraint constraint : constraints) {
            snapshot.put(constraint.startConnection(), constraint.startConnection().getPosition());
            snapshot.put(constraint.endConnection(), constraint.endConnection().getPosition());
        }
        return new ConstraintSolverMemento(snapshot);
    }

    /**
     * Restaura o estado do resolvedor a partir de um {@link ConstraintSolverMemento}.
     */
    public void setMemento(ConstraintSolverMemento memento) {
        for (Map.Entry<Graphic, Point> entry : memento.getGraphicPositions().entrySet()) {
            entry.getKey().setPosition(entry.getValue());
        }
    }
}
