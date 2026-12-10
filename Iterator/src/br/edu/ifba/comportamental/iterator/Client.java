package br.edu.ifba.comportamental.iterator;

import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

public class Client {

	private void imprimir(String titulo, Iterator iterator) {
		System.out.println(titulo);
		for (iterator.first(); !iterator.isDone(); iterator.next()) {
			System.out.print(iterator.currentItem() + " ");
		}
		System.out.println();
	}

	public void run() {
		Agregate agregate = new Agregate();

		for (int i = 1; i <= 10; i++) {
			agregate.append(i * 10);
		}

		System.out.println("Agregado (" + agregate.count() + " elementos): " + agregate);

		Iterator asc = agregate.createIterator(TipoIterator.ASC);
		Iterator desc = agregate.createIterator(TipoIterator.DESC);

		this.imprimir("Iteração ascendente:", asc);
		this.imprimir("Iteração descendente:", desc);

	
		
		for (asc.first(), desc.first(); !asc.isDone() || !desc.isDone(); asc.next(), desc.next())
			System.out.println(asc.currentItem() + "--" + desc.currentItem());

		IntUnaryOperator multiplyTres = x -> x * 3;
		Iterator interno = agregate.createIterator(TipoIterator.INTERNO);
		interno.apply(multiplyTres);

		System.out.println("\nApós aplicar função (*3) com iterador interno:");
		System.out.println("Agregado (" + agregate.count() + " elementos): " + agregate);
		this.imprimir("Iteração ascendente após somar 1:", asc);
		
	}
	
	
	public static void main(String[] args) {
		new Client().run();
	}
}
