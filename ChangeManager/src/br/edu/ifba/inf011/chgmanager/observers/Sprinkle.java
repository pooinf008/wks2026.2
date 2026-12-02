package br.edu.ifba.inf011.chgmanager.observers;

import br.edu.ifba.inf011.chgmanager.AbstractObserver;
import br.edu.ifba.inf011.chgmanager.Subject;
import br.edu.ifba.inf011.chgmanager.subjects.SensorFumaca;
import br.edu.ifba.inf011.chgmanager.subjects.SensorTemperatura;

public class Sprinkle extends AbstractObserver {

	public Sprinkle(String name) {
		super(name);
	}
	
	
    @Override
    public void updateSensorFumacaState(SensorFumaca subject) {
    	if(subject.fumaca())
    		System.out.println("🔔 " + this.toString() + " ligado!");
    }
    
    @Override
    public void updateSensorTemperaturaState(SensorTemperatura subject) {
    	if(subject.temperatura() > 50)
    		System.out.println("🔔 " + this.toString() + " ligado!");
    }
	

}
