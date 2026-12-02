package br.edu.ifba.inf011.chgmanager;

import br.edu.ifba.inf011.chgmanager.subjects.SensorFumaca;
import br.edu.ifba.inf011.chgmanager.subjects.SensorTemperatura;

public abstract class AbstractObserver implements Observer {
	
    private final String observerName;

    public AbstractObserver(String name) {
        this.observerName = name;
    }

    public void updateSensorFumacaState(SensorFumaca sf) {};
    public void updateSensorTemperaturaState(SensorTemperatura st) {};
    
    @Override
    public void update(Subject subject) {
        if (subject instanceof SensorFumaca sf)
        	this.updateSensorFumacaState((SensorFumaca)sf);
        else if (subject instanceof SensorTemperatura st)	
        	this.updateSensorTemperaturaState((SensorTemperatura)st);
        else
            System.out.println("🔔 " + observerName + " atualizado por notificação consolidada!");
    }
    
    
    public String toString() {
    	return this.observerName;
    }
}