package br.edu.ifba.inf011.model.workloads;

public abstract class ClusterBancoDados {

	protected String dbNode;
	protected String dataDisk;
	
	protected Boolean withSnapShot;
	protected Boolean withLog;
	protected Boolean withAntiDDos;
	
	
	public ClusterBancoDados(Boolean withSnapShot, Boolean withLog, Boolean withAntiDDos) {
		this.withSnapShot = withSnapShot;
		this.withLog = withLog;
		this.withAntiDDos = withAntiDDos;
	}
	
	
	
//	public void deploy() {
//        this.dbNode = this.alocarVirtualComputer("DB-Coordinator", 8, 64, false);
//        this.dataDisk = this.provisionarStorage("Data-Storage", 5000, "PREMIUM_NVME");
//        this.conectarStorageVC(this.dbNode, this.dataDisk);
//        this.configurarRegrasFirewall(this.dbNode, "5432", "10.0.0.0/16");
//    }
	
	public void deploy() {
		System.out.println("Orquestrando Cluster de Banco de Dados...");
	
		//Virtual Computer
		if(this.withLog)
	    	System.out.println("[AUDIT LOG] Iniciando alocação computacional: DB-Coordinator ( 8vCPUs, 64 GB RAM, Otimizado: false)");
	    this.dbNode = this.alocarVirtualComputer("DB-Coordinator", 8, 64, false);
	    if(this.withLog)
	    	System.out.println("[AUDIT LOG] Instância alocada com sucesso. ID gerado: " +  this.dbNode);
	    if(this.withAntiDDos)
			System.out.println("SecOps (Anti-DDoS): Habilitando escudo de mitigação de tráfego L3/L4 para a instância '" + this.dbNode + "'.");
	    
		//Storage 
	    if(this.withLog)
	    	System.out.println("[AUDIT LOG] Iniciando requisição de storage: Data-Storage (5000GB, Camada: PREMIUM_NVME)");
	    this.dataDisk = this.provisionarStorage("Data-Storage", 5000, "PREMIUM_NVME");
	    if(this.withLog)
	    	System.out.println("[AUDIT LOG] Storage provisionado com sucesso. ID gerado: " +  this.dataDisk);
	    if(this.withSnapShot)
			System.out.println("DataOps (Backup): Configurando política de snapshots diários automatizados para o volume '" + this.dataDisk + "'.");
	
	    
	    //Conectando VC ao Storage
	    if(this.withLog)
	    	System.out.println("[AUDIT LOG] Solicitando anexo de volume '" + this.dataDisk  + "' à instância computacional '" + this.dbNode + "'");
	    this.conectarStorageVC(this.dbNode, this.dataDisk);
	    
	  //Firewall
	    if(this.withLog)
	    	System.out.println("[AUDIT LOG] Solicitando alteração de Firewall no nó '" + this.dbNode + "' | Regras: portas 5432 da origem 10.0.0.0/16");
	    this.configurarRegrasFirewall(this.dbNode, "5432", "10.0.0.0/16");
	}	

	
	
	protected abstract void configurarRegrasFirewall(String targetNode, String allowedPorts, String sourceIp);
	protected abstract void conectarStorageVC(String computeId, String storageId);
	protected abstract String provisionarStorage(String volumeName, int capacityGb, String diskTier);
	protected abstract String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized);

}
