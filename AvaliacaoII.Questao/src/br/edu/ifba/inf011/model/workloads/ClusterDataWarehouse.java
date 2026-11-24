package br.edu.ifba.inf011.model.workloads;

public abstract class ClusterDataWarehouse extends ClusterBancoDados{

	private String lakeDisk;
	
	public ClusterDataWarehouse(Boolean withSnapShot, Boolean withLog, Boolean withAntiDDos) {
		super(withSnapShot, withLog, withAntiDDos);
	}	
	
	public void deploy() {
		super.deploy();
	}
	
	public void escalarAltaCarga(int qtdeNos) {
		
		//Storage 
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Iniciando requisição de storage: DW-Storage-2 (5000GB, Camada: HIGH_THROUGHPUT)");
		this.lakeDisk = this.provisionarStorage("DW-Storage-2", 5000, "HIGH_THROUGHPUT");
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Storage provisionado com sucesso. ID gerado: " + this.lakeDisk);
        if(this.withSnapShot)
    		System.out.println("DataOps (Backup): Configurando política de snapshots diários automatizados para o volume '" + this.lakeDisk + "'.");        
		
        //Conectando VC ao Storage
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Solicitando anexo de volume '" + this.lakeDisk  + "' à instância computacional '" + this.dbNode + "'");
		this.conectarStorageVC(this.dbNode, this.lakeDisk);


		for(int iCont = 0; iCont < qtdeNos; iCont++) {
			//Virtual Computer
			if(this.withLog)
	        	System.out.println("[AUDIT LOG] Iniciando alocação computacional: DW-Worker-" + iCont + " (16 vCPUs, 64 GB RAM, Otimizado: true)");
			String workerNode = this.alocarVirtualComputer("DW-Worker-" + iCont, 16, 64, true);
	        if(this.withLog)
	        	System.out.println("[AUDIT LOG] Instância alocada com sucesso. ID gerado: " +  workerNode);
	        if(this.withAntiDDos)
				System.out.println("SecOps (Anti-DDoS): Habilitando escudo de mitigação de tráfego L3/L4 para a instância '" + workerNode + "'.");			

	        //Conectando VC ao Storage
	        if(this.withLog)
	        	System.out.println("[AUDIT LOG] Solicitando anexo de volume '" + this.lakeDisk  + "' à instância computacional '" + workerNode + "'");
	        this.conectarStorageVC(workerNode, this.lakeDisk);
		}	
	}


}
