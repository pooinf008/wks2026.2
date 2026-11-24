package br.edu.ifba.inf011.model.workloads;

public abstract class ServidorWeb {
	
	protected Boolean withSnapShot;
	protected Boolean withLog;
	protected Boolean withAntiDDos;
	
	protected String webNode;
	protected String osDisk;
	
	
	
	public ServidorWeb(Boolean withSnapShot, Boolean withLog, Boolean withAntiDDos) {
		this.withSnapShot = withSnapShot;
		this.withLog = withLog;
		this.withAntiDDos = withAntiDDos;
	}
	
	
	public void deploy() {
        System.out.println("Orquestrando Servidor Web...");
        
        

		//Virtual Computer
		if(this.withLog)
        	System.out.println("[AUDIT LOG] Iniciando alocação computacional: Web-Frontend (4 vCPUs, 8GB RAM, Otimizado: false)");
        this.webNode = this.alocarVirtualComputer("Web-Frontend", 4, 8, false);
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Instância alocada com sucesso. ID gerado: " +  this.webNode);
        if(this.withAntiDDos)
			System.out.println("SecOps (Anti-DDoS): Habilitando escudo de mitigação de tráfego L3/L4 para a instância '" + this.webNode + "'.");
        
		//Storage 
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Iniciando requisição de storage: OS-Disk (50GB, Camada: STANDARD)");
        this.osDisk = this.provisionarStorage("OS-Disk", 50, "STANDARD");
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Storage provisionado com sucesso. ID gerado: " +  this.osDisk);
        if(this.withSnapShot)
    		System.out.println("DataOps (Backup): Configurando política de snapshots diários automatizados para o volume '" + this.osDisk + "'.");
        
        //Conectando VC ao Storage
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Solicitando anexo de volume '" + this.osDisk  + "' à instância computacional '" + this.webNode + "'");
        this.conectarStorageVC(this.webNode, this.osDisk);
        
      //Firewall
       if(this.withLog)
        	System.out.println("[AUDIT LOG] Solicitando alteração de Firewall no nó '" + this.webNode + "' | Regras: portas 80, 443 da origem 0.0.0.0/0");
        this.configurarRegrasFirewall(this.webNode, "80, 443", "0.0.0.0/0");
        
        //Balanceamento de carga
        if(this.withLog)
        	System.out.println("[AUDIT LOG] Solicitando registro do nó '" + this.webNode + "' no balanceador 'Web-LB'");
        this.ajustarBalanceamentoCarga("Web-LB", this.webNode);
        
    }	

	protected abstract void ajustarBalanceamentoCarga(String lbName, String targetNode);
	protected abstract void configurarRegrasFirewall(String targetNode, String allowedPorts, String sourceIp);
	protected abstract void conectarStorageVC(String computeId, String storageId);
	protected abstract String provisionarStorage(String volumeName, int capacityGb, String diskTier);
	protected abstract String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized);
	
}
