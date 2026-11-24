package br.edu.ifba.inf011.model;

import br.edu.ifba.inf011.model.workloads.ClusterBancoDados;
import br.edu.ifba.inf011.model.workloads.ClusterDataWarehouse;
import br.edu.ifba.inf011.model.workloads.ServidorWeb;
import br.edu.ifba.inf011.model.workloads.aws.AWSImplementor;
import br.edu.ifba.inf011.model.workloads.azure.AzureImplementor;
import br.edu.ifba.inf011.model.workloads.decorator.AntiDDosDecorator;
import br.edu.ifba.inf011.model.workloads.decorator.LogDecorator;
import br.edu.ifba.inf011.model.workloads.decorator.SnapshotDecorator;

public class WorkloadManager {
	
	public void runServidorWEB() {
		ServidorWeb servidorWeb = new ServidorWeb(new LogDecorator(new AzureImplementor()));
		servidorWeb.deploy();
	}
	
	public void runDataBase() {
		ClusterBancoDados clusterBD =  new ClusterBancoDados(new SnapshotDecorator(new AWSImplementor()));
		clusterBD.deploy();
	}		
	
	public void runDataWarehouse() {
		ClusterDataWarehouse clusterDW = new ClusterDataWarehouse(new SnapshotDecorator(new AntiDDosDecorator(new AWSImplementor())));
		clusterDW.deploy();
		clusterDW.escalarAltaCarga(2);
	}	
	
	public void runAll() {
		this.runServidorWEB();
		System.out.println();
		this.runDataBase();
		System.out.println();
		this.runDataWarehouse();
	}
	
	public static void main(String[] args) {
		new WorkloadManager().runAll();
	}

}
