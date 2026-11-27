package br.edu.ifba.inf011.comportamental.memento.motivacao;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Participante Memento na seção Motivação do GoF ({@code ConstraintSolverMemento}).
 *
 * <p>Encapsula um retrato do estado interno do {@link ConstraintSolver} (posições dos objetos
 * gráficos e estado das restrições) para que o {@link MoveCommand} possa desfazer uma operação
 * de movimentação sem ter acesso às estruturas internas do resolvedor de restrições.</p>
 */
public class ConstraintSolverMemento {

    private final Map<Graphic, Point> graphicPositions;

    ConstraintSolverMemento(Map<Graphic, Point> graphicPositions) {
        this.graphicPositions = Collections.unmodifiableMap(new LinkedHashMap<>(graphicPositions));
    }

    Map<Graphic, Point> getGraphicPositions() {
        return graphicPositions;
    }
}
