package br.edu.ifba.inf011.comportamental.memento.motivacao;

/**
 * Participante Caretaker na seção Motivação do GoF ({@code MoveCommand}).
 *
 * <p>Armazena um {@link ConstraintSolverMemento} antes de mover o objeto gráfico {@code target}
 * e acionar o {@link ConstraintSolver}. Ao desfazer ({@link #unexecute()}), utiliza o memento
 * armazenado para restaurar o estado exato do {@code ConstraintSolver} e dos objetos conectados.</p>
 */
public class MoveCommand {

    private ConstraintSolverMemento state;
    private final Point delta;
    private final Graphic target;

    public MoveCommand(Graphic target, Point delta) {
        this.target = target;
        this.delta = delta;
    }

    public void execute() {
        ConstraintSolver solver = ConstraintSolver.instance();
        this.state = solver.createMemento();
        this.target.move(delta);
        solver.solve();
    }

    public void unexecute() {
        ConstraintSolver solver = ConstraintSolver.instance();
        this.target.move(new Point(-delta.x(), -delta.y()));
        solver.setMemento(this.state);
        solver.solve();
    }
}
