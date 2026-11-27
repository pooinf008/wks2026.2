package br.edu.ifba.inf011.comportamental.memento.estrutura;

/**
 * Participante Memento (estrutura GoF).
 *
 * <p>Armazena o estado interno do objeto {@link Originator}. O Memento protege contra o acesso
 * por outros objetos que não sejam o {@code Originator}.</p>
 *
 * <p>Na estrutura do GoF, o Memento possui duas interfaces:
 * <ul>
 *   <li><b>Interface estreita (narrow):</b> vista pelo {@link Caretaker}, que só pode passar o
 *       memento adiante sem inspecionar nem modificar seu estado.</li>
 *   <li><b>Interface ampla (wide):</b> vista pelo {@link Originator}, permitindo acessar todos os
 *       dados necessários para restaurar seu estado anterior (em Java, representada pelo acesso
 *       de pacote ao construtor, {@code getState()} e {@code setState(String)}).</li>
 * </ul></p>
 */
public class Memento {

    private String state;

    Memento(String state) {
        this.state = state;
    }

    String getState() {
        return state;
    }

    void setState(String state) {
        this.state = state;
    }
}
