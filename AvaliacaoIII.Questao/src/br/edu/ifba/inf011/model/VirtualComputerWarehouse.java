package br.edu.ifba.inf011.model;

public interface VirtualComputerWarehouse {
	
	public VirtualMachine criarVirtualComputerPadrao(String id, Boolean verbose);
	public VirtualMachine criarVirtualComputerAdicional(String id, Boolean verbose);
	public VirtualMachine criarVirtualComputerDW(String id, Boolean verbose);
	public Storage criarDiscoExtra(Boolean verbose);
	
	
	
	
	
	
}
