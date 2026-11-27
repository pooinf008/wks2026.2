package br.edu.ifba.inf011.comportamental.memento.motivacao;

/**
 * Representa um objeto gráfico do editor que pode ser movido e conectado a outros objetos
 * por meio de restrições gerenciadas pelo {@link ConstraintSolver}.
 */
public class Graphic {

    private final String name;
    private Point position;

    public Graphic(String name, Point position) {
        this.name = name;
        this.position = position;
    }

    public void move(Point delta) {
        this.position = this.position.translate(delta);
    }

    public Point getPosition() {
        return position;
    }

    void setPosition(Point position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + "@" + position;
    }
}
