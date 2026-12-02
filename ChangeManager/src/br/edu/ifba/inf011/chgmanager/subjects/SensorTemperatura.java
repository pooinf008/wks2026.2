package br.edu.ifba.inf011.chgmanager.subjects;

import br.edu.ifba.inf011.chgmanager.AbstractSubject;

public class SensorTemperatura extends AbstractSubject{

    private Double temperatura;
	
	public SensorTemperatura(String name, Double temperaturaInicial) {
		super(name);
		this.temperatura = temperaturaInicial;
		
	}

	public void setTemperatura(Double novaTemperatura) {
		this.temperatura = novaTemperatura;
	    this.notifyObservers();
    }
	
	public Double temperatura() {
		return this.temperatura;
	}

}
