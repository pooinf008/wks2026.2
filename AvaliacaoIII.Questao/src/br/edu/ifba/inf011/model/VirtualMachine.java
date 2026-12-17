package br.edu.ifba.inf011.model;

public interface VirtualMachine {
	
	public void start();
	public void stop();
	public void terminate();
	public void anexarDisco(Storage disco);
	public double calcularCustoHora();
	public void suspend();
	public String getId();
	public StatusVirtualMachine getStatus();

}
