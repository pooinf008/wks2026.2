package br.edu.ifba.comportamental.iterator;

public class IteratorAsc implements Iterator {

	private final Agregate agregate;
	private int index;

	public IteratorAsc(Agregate agregate) {
		if (agregate == null) {
			throw new IllegalArgumentException("O agregado não pode ser nulo.");
		}
		this.agregate = agregate;
		this.first();
	}

	@Override
	public void first() {
		this.index = 0;
	}

	@Override
	public void next() {
		if (!this.isDone()) {
			this.index++;
		}
	}

	@Override
	public boolean isDone() {
		return this.index >= this.agregate.count();
	}

	@Override
	public int currentItem() {
		if (this.isDone())
			throw new IllegalStateException("Iterador fora dos limites.");
		return this.agregate.get(this.index);
	}
}
