package br.edu.ifba.inf011.chgmanager.subjects;

import br.edu.ifba.inf011.chgmanager.AbstractSubject;

public class SensorFumaca extends AbstractSubject{

    private Boolean temFumaca;
	
	public SensorFumaca(String name) {
		super(name);
		this.temFumaca = Boolean.FALSE;
	}

	public void detectouFumaca() {
		this.temFumaca = Boolean.TRUE;
	    this.notifyObservers();
    }
	
	public Boolean fumaca() {
		return this.temFumaca;
	}
	
	

}
