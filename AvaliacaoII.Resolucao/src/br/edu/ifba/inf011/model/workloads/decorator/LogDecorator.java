package br.edu.ifba.inf011.model.workloads.decorator;

import br.edu.ifba.inf011.model.workloads.CloudImplementor;

public class LogDecorator extends CloudImplementorDecorator {
	
	public LogDecorator(CloudImplementor implementor) {
		super(implementor);
	}

	@Override
	public void configurarRegrasFirewall(String targetNode, String allowedPorts, String sourceIp) {
		System.out.println("[AUDIT LOG] Solicitando alteração de Firewall no nó '" + targetNode + "' | Regras: portas " + allowedPorts + " da origem " + sourceIp);
		super.configurarRegrasFirewall(targetNode, allowedPorts, sourceIp);
	}

	@Override
	public void conectarStorageVC(String computeId, String storageId) {
		System.out.println("[AUDIT LOG] Solicitando anexo de volume '" + storageId + "' à instância computacional '" + computeId + "'");
		super.conectarStorageVC(computeId, storageId);
	}

	@Override
	public String provisionarStorage(String volumeName, int capacityGb, String diskTier) {
		System.out.println("[AUDIT LOG] Iniciando requisição de storage: " + volumeName + " (" + capacityGb + "GB, Camada: " + diskTier + ")");
		String idRetornado = super.provisionarStorage(volumeName, capacityGb, diskTier);
		System.out.println("[AUDIT LOG] Storage provisionado com sucesso. ID gerado: " + idRetornado);
		return idRetornado;
	}

	@Override
	public String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized) {
		System.out.println("[AUDIT LOG] Iniciando alocação computacional: " + nodeName + " (" + vCpus + " vCPUs, " + ramGb + "GB RAM, Otimizado: " + computeOptimized + ")");
		String idRetornado = super.alocarVirtualComputer(nodeName, vCpus, ramGb, computeOptimized);
		System.out.println("[AUDIT LOG] Instância alocada com sucesso. ID gerado: " + idRetornado);
		return idRetornado;
	}

	@Override
	public void ajustarBalanceamentoCarga(String lbName, String targetNode) {
		System.out.println("[AUDIT LOG] Solicitando registro do nó '" + targetNode + "' no balanceador '" + lbName + "'");
		super.ajustarBalanceamentoCarga(lbName, targetNode);
	}	
}