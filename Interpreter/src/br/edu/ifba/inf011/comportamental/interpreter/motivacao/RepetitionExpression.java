package br.edu.ifba.inf011.comportamental.interpreter.motivacao;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/**
 * Classe RepetitionExpression da seção Motivação do padrão Interpreter (GoF).
 * Representa zero ou mais repetições de uma subexpressão (repetition*).
 */
public class RepetitionExpression extends RegularExpression {

    private final RegularExpression repetition;

    public RepetitionExpression(RegularExpression repetition) {
        this.repetition = repetition;
    }

    @Override
    public Set<Integer> interpret(Context context, int position) {
        Set<Integer> result = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();
        result.add(position);
        queue.add(position);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int nextPos : repetition.interpret(context, current)) {
                if (result.add(nextPos)) {
                    queue.add(nextPos);
                }
            }
        }
        return result;
    }
}
