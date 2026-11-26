package br.edu.ifba.inf011.comportamental.tm.estrutura;

/**
 * Participante: AbstractClass (Classe Abstrata)
 *
 * Conforme o GoF (seção Estrutura e Participantes):
 * - Define operações primitivas abstratas que as subclasses concretas definem
 *   para implementar etapas de um algoritmo.
 * - Implementa um método template (templateMethod) que define o esqueleto de
 *   um algoritmo. O método template chama operações primitivas, bem como
 *   operações definidas em AbstractClass ou aquelas de outros objetos.
 */
public abstract class AbstractClass {

    /**
     * Método Template: define o esqueleto do algoritmo em uma sequência fixa
     * de passos, delegando às subclasses a implementação das operações primitivas.
     * Declarado como final para impedir que subclasses alterem a estrutura do algoritmo.
     */
    public final void templateMethod() {
        System.out.println("[AbstractClass] Iniciando execução do templateMethod()...");
        primitiveOperation1();
        primitiveOperation2();
        System.out.println("[AbstractClass] Finalizando execução do templateMethod().");
    }

    /**
     * Operação primitiva 1 a ser implementada pelas subclasses concretas.
     */
    protected abstract void primitiveOperation1();

    /**
     * Operação primitiva 2 a ser implementada pelas subclasses concretas.
     */
    protected abstract void primitiveOperation2();
}
