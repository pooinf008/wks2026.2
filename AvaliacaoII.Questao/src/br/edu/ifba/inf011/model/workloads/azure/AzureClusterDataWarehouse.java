package br.edu.ifba.inf011.model.workloads.azure;

import br.edu.ifba.inf011.model.workloads.ClusterDataWarehouse;

public class AzureClusterDataWarehouse extends ClusterDataWarehouse{

	public AzureClusterDataWarehouse(Boolean withSnapShot, Boolean withLog, Boolean withAntiDDos) {
		super(withSnapShot, withLog, withAntiDDos);
	}


	@Override
	public void configurarRegrasFirewall(String targetNode, String allowedPorts, String sourceIp) {
		System.out.println("Azure NSG: Liberando tráfego na porta " + allowedPorts);
	}

	@Override
	public void conectarStorageVC(String computeId, String storageId) {
		System.out.println("Azure Compute: Anexando Managed Disk '" + storageId + "' à Máquina Virtual '" + computeId + "'.");
	}

	@Override
	public String provisionarStorage(String volumeName, int capacityGb, String diskTier) {
		System.out.println("Azure Storage: Provisionando Managed Disk '" + volumeName + "' com " + capacityGb + "GB (Camada: " + diskTier + ").");
		return volumeName;
	}

	@Override
	public String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized) {
		System.out.println("Azure Resource Manager: Criando VM '" + nodeName + "' tamanho Standard.");
		return nodeName;
	}	
}
