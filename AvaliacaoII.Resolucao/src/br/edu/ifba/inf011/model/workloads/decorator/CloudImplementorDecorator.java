package br.edu.ifba.inf011.model.workloads.decorator;

import br.edu.ifba.inf011.model.workloads.CloudImplementor;

public class CloudImplementorDecorator implements CloudImplementor{
	
	private CloudImplementor implementor;
	
	public CloudImplementorDecorator(CloudImplementor implementor) {
		this.implementor = implementor;
	}

	@Override
	public void configurarRegrasFirewall(String targetNode, String allowedPorts, String sourceIp) {
		this.implementor.configurarRegrasFirewall(targetNode, allowedPorts, sourceIp);
	}

	@Override
	public void conectarStorageVC(String computeId, String storageId) {
		this.implementor.conectarStorageVC(computeId, storageId);
	}

	@Override
	public String provisionarStorage(String volumeName, int capacityGb, String diskTier) {
		return this.implementor.provisionarStorage(volumeName, capacityGb, diskTier);
	}

	@Override
	public String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized) {
		return this.implementor.alocarVirtualComputer(nodeName, vCpus, ramGb, computeOptimized);
	}

	@Override
	public void ajustarBalanceamentoCarga(String lbName, String targetNode) {
		this.implementor.ajustarBalanceamentoCarga(lbName, targetNode);
	}

}
