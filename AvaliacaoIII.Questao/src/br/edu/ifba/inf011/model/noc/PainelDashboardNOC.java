package br.edu.ifba.inf011.model.noc;

public class PainelDashboardNOC {

	private VolumeStorage volumeStorage;
	private ClusterDB clusterBancoDados;
	private ServidorWeb servidorWeb;
	private ModuloAutoScaling moduloAutoScaling;
	private int totalRedesenhos;

	public PainelDashboardNOC(
		VolumeStorage volumeStorage,
		ClusterDB clusterBancoDados,
		ServidorWeb servidorWeb,
		ModuloAutoScaling moduloAutoScaling
	) {
		this.volumeStorage = volumeStorage;
		this.clusterBancoDados = clusterBancoDados;
		this.servidorWeb = servidorWeb;
		this.moduloAutoScaling = moduloAutoScaling;
	}

	public void notificarMudancaLatenciaStorage(VolumeStorage storage) {
		this.redesenhar("VolumeStorage " + storage.getId());
	}

	public void notificarMudancaStatusDB(ClusterDB banco) {
		this.redesenhar("ClusterDB " + banco.getId());
	}

	public void notificarMudancaServidorWeb(ServidorWeb web) {
		this.redesenhar("ServidorWeb " + web.getId());
	}

	private void redesenhar(String origem) {
		this.totalRedesenhos++;
		System.out.println(String.format(
			"\t\u26A0 [DashboardNOC] Redesenho #%d (disparado por %s) | Storage=%s | Banco=%s | Web=%s | AutoScale=%d/%d (US$ %.4f/h)",
							this.totalRedesenhos, origem,	this.volumeStorage.getStatus(),	this.clusterBancoDados.getStatus(),	
							this.servidorWeb.getStatus(),	this.moduloAutoScaling.getMaquinasEmExecucao(),
							this.moduloAutoScaling.getMaquinasProvisionadas(),	this.moduloAutoScaling.getCustoAdicionalHora()));
	}

	public void resetarMetricas() {
		this.totalRedesenhos = 0;
	}

	public int getTotalRedesenhos() {
		return this.totalRedesenhos;
	}

}
