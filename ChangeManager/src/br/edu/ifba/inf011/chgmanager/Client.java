package br.edu.ifba.inf011.chgmanager;

import br.edu.ifba.inf011.chgmanager.observers.AlarmeTemperatura;
import br.edu.ifba.inf011.chgmanager.observers.Sprinkle;
import br.edu.ifba.inf011.chgmanager.subjects.SensorFumaca;
import br.edu.ifba.inf011.chgmanager.subjects.SensorTemperatura;

public class Client {
	
	
	public void run() {
		System.out.println("=== CENÁRIO 1: ORQUESTRAÇÃO COM SIMPLE CHANGEMANAGER ===");
		        
		SensorTemperatura sensorTemperatura = new SensorTemperatura("Sensor de Temperatura", 25.0);
		SensorFumaca sensorFumaca = new SensorFumaca("Sensor de Fumaça");
		
		Sprinkle sprinkle01 = new Sprinkle("Sprinkle 01");
		AlarmeTemperatura alarme01 = new AlarmeTemperatura("Alarme 01", 50.0);

        sensorTemperatura.attach(sprinkle01);
        sensorTemperatura.attach(alarme01);
        sensorFumaca.attach(sprinkle01);

        this.cascataEventos(sensorTemperatura, sensorFumaca);
        
	}
	
	public void run2() {
		System.out.println("=== CENÁRIO 2: ORQUESTRAÇÃO COM SIMPLE CHANGEMANAGER EXPLICITO ===");
		        
		SensorTemperatura sensorTemperatura = new SensorTemperatura("Sensor de Temperatura", 25.0);
		SensorFumaca sensorFumaca = new SensorFumaca("Sensor de Fumaça");
		
		Sprinkle sprinkle01 = new Sprinkle("Sprinkle 01");
		AlarmeTemperatura alarme01 = new AlarmeTemperatura("Alarme 01", 50.0);

		ChangeManager.instance().register(sensorTemperatura, sprinkle01);
		ChangeManager.instance().register(sensorTemperatura, alarme01);
		ChangeManager.instance().register(sensorFumaca, sprinkle01);

		this.cascataEventos(sensorTemperatura, sensorFumaca);

	}
		

	public void run3() {
		System.out.println("=== CENÁRIO 3: ORQUESTRAÇÃO COM DAG CHANGEMANAGER ===");
		
		SensorTemperatura sensorTemperatura = new SensorTemperatura("Sensor de Temperatura", 25.0);
		SensorFumaca sensorFumaca = new SensorFumaca("Sensor de Fumaça");
		
		Sprinkle sprinkle01 = new Sprinkle("Sprinkle 01");
		AlarmeTemperatura alarme01 = new AlarmeTemperatura("Alarme 01", 50.0);

		ChangeManager.registerInstance(new DAGChangeManager());
		
        sensorTemperatura.attach(sprinkle01);
        sensorTemperatura.attach(alarme01);
        sensorFumaca.attach(sprinkle01);

        this.cascataEventos(sensorTemperatura, sensorFumaca);
        
	}
	
	public void run4() {
		System.out.println("=== CENÁRIO 4: ORQUESTRAÇÃO COM DAG CHANGEMANAGER EXPLICITO ===");
		        
		SensorTemperatura sensorTemperatura = new SensorTemperatura("Sensor de Temperatura", 25.0);
		SensorFumaca sensorFumaca = new SensorFumaca("Sensor de Fumaça");
		
		Sprinkle sprinkle01 = new Sprinkle("Sprinkle 01");
		AlarmeTemperatura alarme01 = new AlarmeTemperatura("Alarme 01", 50.0);

		ChangeManager.registerInstance(new DAGChangeManager());
		ChangeManager.instance().register(sensorTemperatura, sprinkle01);
		ChangeManager.instance().register(sensorTemperatura, alarme01);
		ChangeManager.instance().register(sensorFumaca, sprinkle01);

		this.cascataEventos(sensorTemperatura, sensorFumaca);	}	
	
	public void run5() {
		System.out.println("=== CENÁRIO 4: ORQUESTRAÇÃO COM DAG CHANGEMANAGER LOTE EXPLICITO ===");
		        
		SensorTemperatura sensorTemperatura = new SensorTemperatura("Sensor de Temperatura", 25.0);
		SensorFumaca sensorFumaca = new SensorFumaca("Sensor de Fumaça");
		
		Sprinkle sprinkle01 = new Sprinkle("Sprinkle 01");
		AlarmeTemperatura alarme01 = new AlarmeTemperatura("Alarme 01", 50.0);

		DAGChangeManager changeManager = new DAGChangeManager();
		
		ChangeManager.registerInstance(changeManager);
		ChangeManager.instance().register(sensorTemperatura, sprinkle01);
		ChangeManager.instance().register(sensorTemperatura, alarme01);
		ChangeManager.instance().register(sensorFumaca, sprinkle01);

		changeManager.beginBatch();
		this.cascataEventos(sensorTemperatura, sensorFumaca);
        changeManager.endBatch();
	}	
	
	private void cascataEventos(SensorTemperatura sensorTemperatura, SensorFumaca sensorFumaca) {
        sensorTemperatura.setTemperatura(55.0);
        sensorFumaca.detectouFumaca();
        sensorTemperatura.setTemperatura(40.0);
        sensorFumaca.detectouFumaca();
	}
	
	
	public static void main(String[] args) {
		new Client().run();
	}

}
