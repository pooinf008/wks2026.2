package br.edu.ifba.inf011.model.workloads;

public interface CloudImplementor {
	
	public void configurarRegrasFirewall(String targetNode, String allowedPorts, String sourceIp);
	public void conectarStorageVC(String computeId, String storageId);
	public String provisionarStorage(String volumeName, int capacityGb, String diskTier);
	public String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized);
	public void ajustarBalanceamentoCarga(String lbName, String targetNode);	

}
