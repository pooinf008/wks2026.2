package br.edu.ifba.inf011.comportamental.memento.estrutura;

/**
 * Participante Originator (estrutura GoF).
 *
 * <p>Cria um {@link Memento} contendo um retrato (snapshot) de seu estado interno atual e utiliza
 * um {@link Memento} para restaurar seu estado interno.</p>
 */
public class Originator {

    private String state;

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    /**
     * Cria um Memento com o estado atual do Originator.
     *
     * @return novo {@link Memento} contendo {@code state}
     */
    public Memento createMemento() {
        return new Memento(state);
    }

    /**
     * Restaura o estado interno do Originator a partir de um {@link Memento}.
     *
     * @param m memento previamente criado por este Originator
     */
    public void setMemento(Memento m) {
        state = m.getState();
    }
}
