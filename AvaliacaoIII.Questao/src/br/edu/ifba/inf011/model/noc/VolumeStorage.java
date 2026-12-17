package br.edu.ifba.inf011.model.noc;

public class VolumeStorage {

	private String id;
	private int latenciaMs;
	private int limiteLatenciaMs;
	private StatusStorage status;

	private ClusterDB clusterBancoDados;
	private ModuloAutoScaling moduloAutoScaling;
	private PainelDashboardNOC painelDashboardNOC;

	public VolumeStorage(String id, int limiteLatenciaMs) {
		this.id = id;
		this.limiteLatenciaMs = limiteLatenciaMs;
		this.latenciaMs = 10;
		this.status = StatusStorage.SAUDAVEL;
	}

	public void setClusterBancoDados(ClusterDB clusterBancoDados) {
		this.clusterBancoDados = clusterBancoDados;
	}

	public void setModuloAutoScaling(ModuloAutoScaling moduloAutoScaling) {
		this.moduloAutoScaling = moduloAutoScaling;
	}

	public void setPainelDashboardNOC(PainelDashboardNOC painelDashboardNOC) {
		this.painelDashboardNOC = painelDashboardNOC;
	}

	public void atualizarLatencia(int novaLatenciaMs) {
		this.latenciaMs = novaLatenciaMs;
		this.status = (this.latenciaMs > this.limiteLatenciaMs) ? StatusStorage.ALERTA : StatusStorage.SAUDAVEL;
		System.out.println(String.format("[VolumeStorage %s] Latência atualizada para %dms (limite: %dms) -> Novo Status: %s",
										 this.id, this.latenciaMs, this.limiteLatenciaMs, this.status));

		if (this.moduloAutoScaling != null)
			this.moduloAutoScaling.atuarMudancaLatenciaStorage(this);
		if (this.painelDashboardNOC != null)
			this.painelDashboardNOC.notificarMudancaLatenciaStorage(this);
		if (this.clusterBancoDados != null)
			this.clusterBancoDados.reagirMudancaLatenciaStorage(this);
	}

	public String getId() {
		return this.id;
	}


	public int getLatenciaMs() {
		return this.latenciaMs;
	}

	public StatusStorage getStatus() {
		return this.status;
	}

}
