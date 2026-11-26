package br.edu.ifba.inf011.comportamental.tm.motivacao;

/**
 * Classe cliente que demonstra a execução da seção 'Motivação' do padrão
 * Template Method conforme descrito no livro GoF.
 */
public class Cliente {

    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println(" DEMONSTRAÇÃO: TEMPLATE METHOD (MOTIVAÇÃO DO LIVRO GOF)          ");
        System.out.println(" Framework de Aplicação (Application e Document)                 ");
        System.out.println("=================================================================\n");

        Application app = new MyApplication();

        System.out.println("--- Cenário 1: Abrindo documento suportado (.mydoc) ---");
        app.openDocument("relatorio.mydoc");
        System.out.println();

        System.out.println("--- Cenário 2: Tentando abrir documento não suportado ---");
        app.openDocument("imagem.png");
        System.out.println();

        System.out.println("Documentos abertos na aplicação: " + app.getDocuments().size());
        System.out.println("=================================================================");
    }
}
