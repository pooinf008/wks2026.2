package br.edu.ifba.inf011.comportamental.iterator.motivacao;

/**
 * Classe de demonstração do cenário da seção Motivação do padrão Iterator (GoF).
 * Evidencia a iteração polimórfica sobre diferentes implementações de AbstractList
 * (List e SkipList) e a possibilidade de múltiplas travessias simultâneas sobre
 * o mesmo objeto de lista.
 */
public class Main {

    public static <T> void printElements(AbstractList<T> list) {
        Iterator<T> iterator = list.createIterator();
        for (iterator.first(); !iterator.isDone(); iterator.next()) {
            System.out.println(iterator.currentItem());
        }
    }

    public static void main(String[] args) {
        AbstractList<String> list = new List<>();
        list.append("Ana");
        list.append("Bruno");
        list.append("Carlos");

        AbstractList<String> skipList = new SkipList<>();
        skipList.append("Daniela");
        skipList.append("Eduardo");
        skipList.append("Fernanda");

        System.out.println("=== Iteração polimórfica em List ===");
        printElements(list);

        System.out.println("=== Iteração polimórfica em SkipList ===");
        printElements(skipList);

        System.out.println("=== Múltiplas travessias simultâneas na mesma List ===");
        Iterator<String> it1 = list.createIterator();
        Iterator<String> it2 = list.createIterator();

        it1.first();
        it2.first();
        it2.next();

        System.out.println("it1 corrente: " + it1.currentItem());
        System.out.println("it2 corrente: " + it2.currentItem());
    }
}
