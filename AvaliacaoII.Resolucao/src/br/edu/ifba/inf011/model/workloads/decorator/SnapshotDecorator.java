package br.edu.ifba.inf011.model.workloads.decorator;

import br.edu.ifba.inf011.model.workloads.CloudImplementor;

public class SnapshotDecorator extends CloudImplementorDecorator{

	public SnapshotDecorator(CloudImplementor implementor) {
		super(implementor);
	}
	
	@Override
	public String provisionarStorage(String volumeName, int capacityGb, String diskTier) {
		String volumeProvisionado =  super.provisionarStorage(volumeName, capacityGb, diskTier);
		System.out.println("DataOps (Backup): Configurando política de snapshots diários automatizados para o volume '" + volumeProvisionado + "'.");
		return volumeProvisionado;
	}

}
