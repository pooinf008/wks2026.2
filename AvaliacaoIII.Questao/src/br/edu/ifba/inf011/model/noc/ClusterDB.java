package br.edu.ifba.inf011.model.noc;

import br.edu.ifba.inf011.model.VirtualMachine;

public class ClusterDB {

	private String id;

	private VirtualMachine host;
	private StatusClusterDB status;
	private int tempoMedioQueryMs;

	private ServidorWeb servidorWeb;
	private ModuloAutoScaling moduloAutoScaling;
	private PainelDashboardNOC painelDashboardNOC;

	public ClusterDB(String id, VirtualMachine host) {
		this.id = id;
		this.host = host;
		this.status = StatusClusterDB.SAUDAVEL;
		this.tempoMedioQueryMs = 15;
	}

	public void setServidorWeb(ServidorWeb servidorWeb) {
		this.servidorWeb = servidorWeb;
	}

	public void setModuloAutoScaling(ModuloAutoScaling moduloAutoScaling) {
		this.moduloAutoScaling = moduloAutoScaling;
	}

	public void setPainelDashboardNOC(PainelDashboardNOC painelDashboardNOC) {
		this.painelDashboardNOC = painelDashboardNOC;
	}

	public void reagirMudancaLatenciaStorage(VolumeStorage volume) {
		if (volume.getStatus() == StatusStorage.ALERTA)
			this.degradar();
		else
			restaurar();
		this.notificarDependentes();
	}

	private void restaurar() {
		this.status = StatusClusterDB.SAUDAVEL;
		System.out.println(String.format(
			"[ClusterDB %s | Host %s (%s)] Storage normalizado -> Novo Status: %s",
			this.id, this.host.getId(), this.host.getStatus(), this.status));
	}

	private void degradar() {
		this.status = StatusClusterDB.DEGRADADO;
		System.out.println(String.format(
			"[ClusterDB %s | Host %s (%s)] Storage degradado -> Novo Status: %s",
			this.id, this.host.getId(), this.host.getStatus(), this.status));
	}

	public void simularDegradacaoInterna(int novoTempoQueryMs) {
		this.tempoMedioQueryMs = novoTempoQueryMs;
		this.status = (this.tempoMedioQueryMs > 200) ? StatusClusterDB.DEGRADADO : StatusClusterDB.SAUDAVEL;
		System.out.println(String.format(
			"[ClusterDB %s | Host %s (%s)] -> Status: %s",
			this.id, this.host.getId(), this.host.getStatus(), this.status));
		this.notificarDependentes();
	}

	private void notificarDependentes() {
		if (this.moduloAutoScaling != null) {
			this.moduloAutoScaling.atuarMudancaStatusDB(this);
		}
		if (this.painelDashboardNOC != null) {
			this.painelDashboardNOC.notificarMudancaStatusDB(this);
		}
		if (this.servidorWeb != null) {
			this.servidorWeb.reagirBancoDegradado(this);
		}
	}

	public String getId() {
		return this.id;
	}

	public VirtualMachine getHost() {
		return this.host;
	}

	public StatusClusterDB getStatus() {
		return this.status;
	}

	public int getTempoMedioQueryMs() {
		return this.tempoMedioQueryMs;
	}

}
