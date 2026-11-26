package br.edu.ifba.inf011.comportamental.tm.estrutura;

/**
 * Classe cliente para demonstrar a execução da estrutura do padrão Template Method
 * conforme o livro GoF.
 */
public class Client {

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println(" DEMONSTRAÇÃO: TEMPLATE METHOD (ESTRUTURA GOF)           ");
        System.out.println("=========================================================\n");

        AbstractClass instance = new ConcreteClass();
        instance.templateMethod();

        System.out.println("\n=========================================================");
    }
}
