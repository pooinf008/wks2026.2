package br.edu.ifba.inf011.comportamental.tm.estrutura;

/**
 * Participante: ConcreteClass (Classe Concreta)
 *
 * Conforme o GoF (seção Estrutura e Participantes):
 * - Implementa as operações primitivas para realizar etapas específicas da
 *   subclasse no algoritmo definido em AbstractClass.
 */
public class ConcreteClass extends AbstractClass {

    @Override
    protected void primitiveOperation1() {
        System.out.println("  [ConcreteClass] Executando primitiveOperation1()");
    }

    @Override
    protected void primitiveOperation2() {
        System.out.println("  [ConcreteClass] Executando primitiveOperation2()");
    }
}
