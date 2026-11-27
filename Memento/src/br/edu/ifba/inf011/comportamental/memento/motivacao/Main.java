package br.edu.ifba.inf011.comportamental.memento.motivacao;

/**
 * Demonstração do cenário descrito na seção Motivação do padrão Memento (GoF):
 * um editor gráfico com restrições de conectividade e suporte a desfazer (undo).
 */
public class Main {

    public static void main(String[] args) {
        Graphic caixaA = new Graphic("CaixaA", new Point(10, 10));
        Graphic caixaB = new Graphic("CaixaB", new Point(30, 10));

        ConstraintSolver solver = ConstraintSolver.instance();
        solver.addConstraint(caixaA, caixaB);

        System.out.println("Inicial:   " + caixaA + " | " + caixaB);

        MoveCommand moveCommand = new MoveCommand(caixaA, new Point(25, 15));
        moveCommand.execute();
        System.out.println("Após Move: " + caixaA + " | " + caixaB);

        moveCommand.unexecute();
        System.out.println("Após Undo: " + caixaA + " | " + caixaB);
    }
}
