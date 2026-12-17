package br.edu.ifba.inf011.model;

import br.edu.ifba.inf011.model.aws.AwsVirtualComputerWarehouse;
import br.edu.ifba.inf011.model.noc.ClusterDB;
import br.edu.ifba.inf011.model.noc.ModuloAutoScaling;
import br.edu.ifba.inf011.model.noc.PainelDashboardNOC;
import br.edu.ifba.inf011.model.noc.ServidorWeb;
import br.edu.ifba.inf011.model.noc.VolumeStorage;

public class ClientObservabilidade {

	private VolumeStorage volumeStorage;
	private ClusterDB clusterBancoDados;
	private ServidorWeb servidorWeb;
	private ModuloAutoScaling moduloAutoScaling;
	private PainelDashboardNOC painelDashboardNOC;
	private VirtualComputerWarehouse vcWarehouse;
	private Boolean verbose;
	
	public ClientObservabilidade(VirtualComputerWarehouse vcWarehouse) {
		this(vcWarehouse, Boolean.FALSE);
	}
	
	public ClientObservabilidade(VirtualComputerWarehouse vcWarehouse, Boolean verbose) {
		this.vcWarehouse = vcWarehouse;
		this.verbose = verbose;
	}	

	private void montarTopologia() {
		
		// Provisiona VirtualComputer do Banco de Dados
		VirtualMachine vmDW = this.vcWarehouse.criarVirtualComputerDW("vm-db-host", this.verbose);
		vmDW.start();

		// Provisiona VirtualComputer do Servidor Web
		VirtualMachine vmWeb = this.vcWarehouse.criarVirtualComputerPadrao("vm-web-host", this.verbose);
		vmWeb.start();		
		
		// Monta os recursos monitorados 
		this.volumeStorage = new VolumeStorage("vol-prod-01", 100);
		this.clusterBancoDados = new ClusterDB("db-cluster-01", vmDW);
		this.servidorWeb = new ServidorWeb("web-frontend-01", vmWeb);
		this.moduloAutoScaling = new ModuloAutoScaling(this.vcWarehouse);
		this.painelDashboardNOC = new PainelDashboardNOC(this.volumeStorage, this.clusterBancoDados, this.servidorWeb, this.moduloAutoScaling);

		// Conecta os componentes (Storage -> Banco -> Web) e os serviços de monitoramento (Dashboard e AutoScaling)
		this.volumeStorage.setClusterBancoDados(this.clusterBancoDados);
		this.volumeStorage.setModuloAutoScaling(this.moduloAutoScaling);
		this.volumeStorage.setPainelDashboardNOC(this.painelDashboardNOC);

		this.clusterBancoDados.setServidorWeb(this.servidorWeb);
		this.clusterBancoDados.setModuloAutoScaling(this.moduloAutoScaling);
		this.clusterBancoDados.setPainelDashboardNOC(this.painelDashboardNOC);

		this.servidorWeb.setModuloAutoScaling(this.moduloAutoScaling);
		this.servidorWeb.setPainelDashboardNOC(this.painelDashboardNOC);
	}

	public void simulaDegradacaoStorage() {
		System.out.println("\n============================================================");
		System.out.println("CENÁRIO 1: Gargalo de disco no VolumeStorage");
		System.out.println("============================================================");		
		this.volumeStorage.atualizarLatencia(450);
		this.imprimirResumoMetricas(1);
	}

	public void recuperacaoStorage() {
		System.out.println("\n============================================================");
		System.out.println("CENÁRIO 2: Normalização do VolumeStorage");
		System.out.println("============================================================");				
		this.volumeStorage.atualizarLatencia(12);
		this.imprimirResumoMetricas(1);
	}

	public void degradacaoBanco() {
		System.out.println("\n============================================================");
		System.out.println("CENÁRIO 3: Degradação interna no ClusterDB");
		System.out.println("============================================================");				
		this.clusterBancoDados.simularDegradacaoInterna(650);
		this.imprimirResumoMetricas(1);
	}

	public void degradacaoServidorWeb() {
		System.out.println("\n============================================================");
		System.out.println("CENÁRIO 4: Pico de requisições isolado no ServidorWeb");
		System.out.println("============================================================");
		this.servidorWeb.simularPicoRequisicoes(1200);
		this.imprimirResumoMetricas(1);
	}

	private void imprimirResumoMetricas(int notificacoesEsperadas) {
		System.out.println("------------------------------------------------------------");
		System.out.println(String.format("[RESUMO] AutoScaling acionado: %d vez(es) (esperado: %d) | VMs no pool: %d (%d RUNNING) | Custo adicional/h: US$ %.4f",
											this.moduloAutoScaling.getTotalAcionamentos(), notificacoesEsperadas,
											this.moduloAutoScaling.getMaquinasProvisionadas(), this.moduloAutoScaling.getMaquinasEmExecucao(),
											this.moduloAutoScaling.getCustoAdicionalHora()));
		System.out.println(String.format("[RESUMO] \u26A0 DashboardNOC redesenhado: %d vez(es) (esperado: %d)",
											this.painelDashboardNOC.getTotalRedesenhos(), notificacoesEsperadas	));
		System.out.println("------------------------------------------------------------");
	}

	
	public void reset() {
		this.moduloAutoScaling.resetarContadorAcionamentos();
		this.painelDashboardNOC.resetarMetricas();
	}

	public void runAll() {
		this.montarTopologia();
		this.reset();
		this.simulaDegradacaoStorage();
		this.recuperacaoStorage();
		this.degradacaoBanco();
		this.degradacaoServidorWeb();
	}

	public static void main(String[] args) {
		new ClientObservabilidade(new AwsVirtualComputerWarehouse()).runAll();
	}

}
