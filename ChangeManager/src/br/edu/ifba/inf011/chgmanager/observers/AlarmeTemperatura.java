package br.edu.ifba.inf011.chgmanager.observers;

import br.edu.ifba.inf011.chgmanager.AbstractObserver;
import br.edu.ifba.inf011.chgmanager.Subject;
import br.edu.ifba.inf011.chgmanager.subjects.SensorFumaca;
import br.edu.ifba.inf011.chgmanager.subjects.SensorTemperatura;

public class AlarmeTemperatura extends AbstractObserver {

	public Double setPoint;
	
	public AlarmeTemperatura(String name, Double setPoint) {
		super(name);
		this.setPoint = setPoint;
	}
    
    @Override
    public void updateSensorTemperaturaState(SensorTemperatura subject) {
    	if(subject.temperatura() > setPoint)
    		System.out.println("🔔 " + this.toString() + " dispara!");
    }
	

}
