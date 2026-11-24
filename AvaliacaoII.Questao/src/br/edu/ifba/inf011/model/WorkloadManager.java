package br.edu.ifba.inf011.model;

import br.edu.ifba.inf011.model.workloads.ClusterBancoDados;
import br.edu.ifba.inf011.model.workloads.ClusterDataWarehouse;
import br.edu.ifba.inf011.model.workloads.ServidorWeb;
import br.edu.ifba.inf011.model.workloads.aws.AwsClusterBancoDados;
import br.edu.ifba.inf011.model.workloads.aws.AwsClusterDataWarehouse;
import br.edu.ifba.inf011.model.workloads.azure.AzureServidorWeb;

public class WorkloadManager {
	
	public void runServidorWEB() {
		ServidorWeb servidorWeb = new AzureServidorWeb(Boolean.FALSE, Boolean.TRUE, Boolean.FALSE);
		servidorWeb.deploy();
	}	
	
	public void runDataBase() {
		ClusterBancoDados clusterBD = new AwsClusterBancoDados(Boolean.TRUE, Boolean.FALSE, Boolean.FALSE);
		clusterBD.deploy();
	}		
	
	public void runDataWarehouse() {
		ClusterDataWarehouse clusterDW = new AwsClusterDataWarehouse(Boolean.TRUE, Boolean.FALSE, Boolean.TRUE);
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
