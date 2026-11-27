package br.edu.ifba.inf011.comportamental.memento.motivacao;

/**
 * Representa uma coordenada bidimensional no editor gráfico.
 */
public record Point(int x, int y) {

    public Point translate(Point delta) {
        return new Point(this.x + delta.x(), this.y + delta.y());
    }
}
