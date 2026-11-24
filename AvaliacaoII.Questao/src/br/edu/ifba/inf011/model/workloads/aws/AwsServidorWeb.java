package br.edu.ifba.inf011.model.workloads.aws;

import br.edu.ifba.inf011.model.workloads.ServidorWeb;

public class AwsServidorWeb extends ServidorWeb{

	public AwsServidorWeb(Boolean withSnapShot, Boolean withLog, Boolean withAntiDDos) {
		super(withSnapShot, withLog, withAntiDDos);
	}

	@Override
	public void ajustarBalanceamentoCarga(String lbName, String targetNode) {
		System.out.println("AWS ELB API: Registrando instância '" + targetNode + "' no balanceador de carga '" + lbName + "'.");
	}

	@Override
	public void configurarRegrasFirewall(String targetNode, String allowedPorts, String sourceIp) {
		System.out.println("AWS Security Group: Abrindo porta " + allowedPorts + " para " + sourceIp + " em " +  targetNode);
		
	}

	@Override
	public void conectarStorageVC(String computeId, String storageId) {
		System.out.println("AWS EC2 API: Anexando volume EBS '" + storageId + "' à instância EC2 '" + computeId + "'.");
	}

	@Override
	public String provisionarStorage(String volumeName, int capacityGb, String diskTier) {
		System.out.println("AWS EBS API: Provisionando volume '" + volumeName + "' com " + capacityGb + "GB (Tipo: " + diskTier + ").");
		return volumeName;
	}

	@Override
	public String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized) {
		System.out.println("AWS EC2 API: Lançando instância '" + nodeName + "' com " + vCpus + " vCPUs.");
		return nodeName;
	}	


}
