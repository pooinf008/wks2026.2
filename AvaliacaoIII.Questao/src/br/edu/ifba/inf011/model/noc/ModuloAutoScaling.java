package br.edu.ifba.inf011.model.noc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.edu.ifba.inf011.model.StatusVirtualMachine;
import br.edu.ifba.inf011.model.VirtualComputerWarehouse;
import br.edu.ifba.inf011.model.VirtualMachine;

public class ModuloAutoScaling {

	private static final int MAQUINAS_POR_ESCALONAMENTO = 2;

	private int totalAcionamentos;
	private int idVM;
	private List<VirtualMachine> instanciasAdicionaisEscaladas;
	private Boolean verbose;
	private VirtualComputerWarehouse vcWarehouse;

	public ModuloAutoScaling(VirtualComputerWarehouse vcWarehouse) {
		this(vcWarehouse, Boolean.FALSE);
	}
	
	public ModuloAutoScaling(VirtualComputerWarehouse vcWarehouse, Boolean verbose) {
		this.reset();
		this.vcWarehouse = vcWarehouse;
		this.verbose = verbose;
	}
	
	
	public void reset() {
		this.totalAcionamentos = 0;
		this.idVM = 0;
		this.instanciasAdicionaisEscaladas = new ArrayList<VirtualMachine>();
	}

	public void atuarMudancaLatenciaStorage(VolumeStorage storage) {
		this.totalAcionamentos++;
		if (storage.getStatus() == StatusStorage.ALERTA)
			this.provisionarInstancias("VolumeStorage " + storage.getId() + " = " + storage.getStatus());
		else
			this.pararInstanciasOciosas("VolumeStorage " + storage.getId() + " = " + storage.getStatus());
	}

	public void atuarMudancaStatusDB(ClusterDB db) {
		this.totalAcionamentos++;
		if (db.getStatus() == StatusClusterDB.DEGRADADO)
			this.provisionarInstancias("ClusterDB " + db.getId() + " = " + db.getStatus());
		else
			this.pararInstanciasOciosas("ClusterDB " + db.getId() + " = " + db.getStatus());
	}

	public void reagirAlteracaoServidorWeb(ServidorWeb servidorWeb) {
		this.totalAcionamentos++;
		if (servidorWeb.getStatus() == StatusServidorWEB.SOBRECARGA)
			this.provisionarInstancias("ServidorWeb " + servidorWeb.getId() + " = " + servidorWeb.getStatus());
		else
			this.pararInstanciasOciosas("ServidorWeb " + servidorWeb.getId() + " = " + servidorWeb.getStatus());
	}

	private void provisionarInstancias(String origem) {
		
		int iniciadas;
		int iCont;
		
		System.out.println(String.format("\t>> [AutoScaling] Acionamento #%d (origem: %s) -> Provisionando +%d VirtualComputers...",
									      this.totalAcionamentos,
									      origem,
									      MAQUINAS_POR_ESCALONAMENTO));

		for(iCont = 0, iniciadas = 0; iCont < this.instanciasAdicionaisEscaladas.size() && iniciadas < MAQUINAS_POR_ESCALONAMENTO; iCont++)
			if (this.instanciasAdicionaisEscaladas.get(iCont).getStatus() == StatusVirtualMachine.STOPPED) {
				this.instanciasAdicionaisEscaladas.get(iCont).start();
				iniciadas++;
			}

		while (iniciadas < MAQUINAS_POR_ESCALONAMENTO) {
			VirtualMachine novaVm = this.vcWarehouse.criarVirtualComputerAdicional(String.format("vm-autoscale-%02d", ++this.idVM), this.verbose);
			novaVm.start();
			this.instanciasAdicionaisEscaladas.add(novaVm);
			iniciadas++;
		}

		System.out.println(String.format("\t>> [AutoScaling] Pool atual: %d VirtualComputers (%d RUNNING) | Custo adicional/h: US$ %.4f",
												this.instanciasAdicionaisEscaladas.size(), this.getMaquinasEmExecucao(), this.getCustoAdicionalHora()));
	}

	private void pararInstanciasOciosas(String origem) {
		System.out.println(String.format("\t>> [AutoScaling] Acionamento #%d (origem: %s) -> Estabilização detectada. Parando VirtualComputers excedentes...",
										  this.totalAcionamentos, origem));

		for (VirtualMachine vm : this.instanciasAdicionaisEscaladas)
			vm.stop();

		System.out.println(String.format("\t>> [AutoScaling] Pool após scale-in: %d VirtualComputers (%d RUNNING) | Custo residual/h: US$ %.4f",
										this.instanciasAdicionaisEscaladas.size(), this.getMaquinasEmExecucao(), this.getCustoAdicionalHora()));
	}

	public void encerrarInstanciasEscaladas() {
		for (VirtualMachine vm : this.instanciasAdicionaisEscaladas) {
			vm.terminate();
		}
	}

	public void resetarContadorAcionamentos() {
		this.totalAcionamentos = 0;
	}

	public int getTotalAcionamentos() {
		return this.totalAcionamentos;
	}

	public int getMaquinasProvisionadas() {
		return this.instanciasAdicionaisEscaladas.size();
	}

	public int getMaquinasEmExecucao() {
		int emExecucao = 0;
		for (VirtualMachine vm : this.instanciasAdicionaisEscaladas) {
			if (vm.getStatus() == StatusVirtualMachine.RUNNING) {
				emExecucao++;
			}
		}
		return emExecucao;
	}

	public double getCustoAdicionalHora() {
		double total = 0.0;
		for (VirtualMachine vm : this.instanciasAdicionaisEscaladas) {
			total += vm.calcularCustoHora();
		}
		return total;
	}

	public List<VirtualMachine> getInstanciasEscaladas() {
		return Collections.unmodifiableList(this.instanciasAdicionaisEscaladas);
	}

}
