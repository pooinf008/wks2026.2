package br.edu.ifba.inf011.model.workloads;

public class ClusterDataWarehouse extends ClusterBancoDados{

	private String lakeDisk;
	
	
	public ClusterDataWarehouse(CloudImplementor implementor) {
		super(implementor);
	}
	
	public void deploy() {
		super.deploy();
	}
	
	public void escalarAltaCarga(int qtdeNos) {
		this.lakeDisk = this.implementor.provisionarStorage("DW-Storage-2", 5000, "HIGH_THROUGHPUT");
		this.implementor.conectarStorageVC(this.dbNode, this.lakeDisk);
		for(int iCont = 0; iCont < qtdeNos; iCont++) {
			String  workerNode = this.implementor.alocarVirtualComputer("DW-Worker-" + iCont, 16, 64, true);
			this.implementor.conectarStorageVC(workerNode, this.lakeDisk);
		}	
	}


}
