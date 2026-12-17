package br.edu.ifba.inf011.model.noc;

import br.edu.ifba.inf011.model.VirtualMachine;

public class ServidorWeb {

	private String id;
	private VirtualMachine host;
	private StatusServidorWEB status;
	private int filaRequisicoes;

	private ModuloAutoScaling moduloAutoScaling;
	private PainelDashboardNOC painelDashboardNOC;

	public ServidorWeb(String id, VirtualMachine host) {
		this.id = id;
		this.host = host;
		this.status = StatusServidorWEB.SAUDAVEL;
		this.filaRequisicoes = 20;
	}

	public void setModuloAutoScaling(ModuloAutoScaling moduloAutoScaling) {
		this.moduloAutoScaling = moduloAutoScaling;
	}

	public void setPainelDashboardNOC(PainelDashboardNOC painelDashboardNOC) {
		this.painelDashboardNOC = painelDashboardNOC;
	}

	public void reagirBancoDegradado(ClusterDB banco) {
		if (banco.getStatus() == StatusClusterDB.DEGRADADO)
			this.sobrecarregar();
		else
			this.normalizar();
		this.notificarDependentes();
	}

	private void normalizar() {
		this.filaRequisicoes = 20;
		this.status = StatusServidorWEB.SAUDAVEL;
		System.out.println(String.format("[ServidorWeb %s | Host %s (%s)] Banco normalizado. Fila de requisições: %d reqs -> Status: %s",
										 this.id, this.host.getId(), this.host.getStatus(), this.filaRequisicoes, this.status));
	}

	private void sobrecarregar() {
		this.filaRequisicoes = 1800;
		this.status = StatusServidorWEB.SOBRECARGA;
		System.out.println(String.format("[ServidorWeb %s | Host %s (%s)] Impactado por ClusterDB degradado. Fila de requisições estourou (%d reqs) -> Status: %s",
										 this.id, this.host.getId(), this.host.getStatus(), this.filaRequisicoes, this.status));
	}

	public void simularPicoRequisicoes(int requisicoesNaFila) {
		this.filaRequisicoes = requisicoesNaFila;
		this.status = (this.filaRequisicoes > 500) ? StatusServidorWEB.SOBRECARGA : StatusServidorWEB.SAUDAVEL;

		System.out.println(String.format(
			"[ServidorWeb %s | Host %s (%s)] Fila de requisições atualizada para %d reqs -> Status: %s",
			this.id, this.host.getId(), this.host.getStatus(), this.filaRequisicoes, this.status
		));

		this.notificarDependentes();
	}

	private void notificarDependentes() {
		if (this.moduloAutoScaling != null)
			this.moduloAutoScaling.reagirAlteracaoServidorWeb(this);
		if (this.painelDashboardNOC != null)
			this.painelDashboardNOC.notificarMudancaServidorWeb(this);
	}

	public String getId() {
		return this.id;
	}

	public VirtualMachine getHost() {
		return this.host;
	}

	public StatusServidorWEB getStatus() {
		return this.status;
	}

	public int getFilaRequisicoes() {
		return this.filaRequisicoes;
	}

}
