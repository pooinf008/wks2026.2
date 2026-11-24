package br.edu.ifba.inf011.model.workloads;

public class ClusterBancoDados{

	protected String dbNode;
	protected String dataDisk;
	
	protected CloudImplementor implementor;
	
	public ClusterBancoDados(CloudImplementor implementor) {
		this.implementor = implementor;
	}
	
	public void deploy() {
		System.out.println("Orquestrando Cluster de Banco de Dados...");
        this.dbNode = this.implementor.alocarVirtualComputer("DB-Coordinator", 8, 64, false);
        this.dataDisk = this.implementor.provisionarStorage("Data-Storage", 5000, "PREMIUM_NVME");
        this.implementor.conectarStorageVC(this.dbNode, this.dataDisk);
        this.implementor.configurarRegrasFirewall(this.dbNode, "5432", "10.0.0.0/16");
    }

}
