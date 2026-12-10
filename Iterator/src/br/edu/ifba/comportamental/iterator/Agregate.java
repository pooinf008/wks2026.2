package br.edu.ifba.comportamental.iterator;

public class Agregate {

	private static final int DEFAULT_CAPACITY = 10;
	private static final double OVERFLOW_FACTOR = 0.8;

	private int[] elements;
	private int count;

	public Agregate() {
		this(DEFAULT_CAPACITY);
	}

	public Agregate(int initialCapacity) {
		if (initialCapacity <= 0) {
			throw new IllegalArgumentException("A capacidade inicial deve ser maior que zero.");
		}
		this.elements = new int[initialCapacity];
		this.count = 0;
	}

	public int count() {
		return this.count;
	}

	public void append(int item) {
		this.elements[this.count++] = item;
		if ((double) this.count / this.elements.length >= OVERFLOW_FACTOR) {
			this.resize();
		}
	}

	public boolean remove(int item) {
		int posicao = this.find(item);
		if(posicao < 0)
			return false;
		for (int j = posicao; j < this.count - 1; j++)
			this.elements[j] = this.elements[j + 1];
		this.elements[--this.count] = 0;
		return true;
	}
	
	public int find(int item) {
		for (int i = 0; i < this.count; i++)
			if (this.elements[i] == item)
				return i;
		return -1;	
	}

	public Iterator createIterator(TipoIterator tipo) {
		return switch (tipo) {
			case ASC -> new IteratorAsc(this);
			case DESC -> new IteratorDesc(this);
			case INTERNO -> new IteratorInterno(this);
		};
	}

	protected int get(int index) {
		if (index < 0 || index >= this.count)
			throw new IndexOutOfBoundsException("Índice fora dos limites: " + index);
		return this.elements[index];
	}

	protected void set(int index, int value) {
		if (index < 0 || index >= this.count)
			throw new IndexOutOfBoundsException("Índice fora dos limites: " + index);
		this.elements[index] = value;
	}

	private void resize() {
		int[] newElements = new int[this.elements.length * 2];
		for (int i = 0; i < this.count; i++)
			newElements[i] = this.elements[i];
		this.elements = newElements;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		for (int i = 0; i < this.count; i++) {
			if (i > 0)
				sb.append(", ");
			sb.append(this.elements[i]);
		}
		sb.append("]");
		return sb.toString();
	}
}
