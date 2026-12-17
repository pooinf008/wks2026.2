package br.edu.ifba.inf011.model;

import br.edu.ifba.inf011.model.aws.AwsVirtualComputerWarehouse;

public class ClientVirtualMachine {


	private VirtualComputerWarehouse vcWarehouse;
	private Boolean verbose;
	
	public ClientVirtualMachine(VirtualComputerWarehouse vcWarehouse) {
		this(vcWarehouse, Boolean.TRUE);
	}
	
	public ClientVirtualMachine(VirtualComputerWarehouse vcWarehouse, Boolean verbose) {
		this.vcWarehouse = vcWarehouse;
		this.verbose = verbose;
	}
	

	
	public void testarEstadoPending() {
		
		System.out.println("\n============================================================");
		System.out.println("TESTES NO ESTADO: PENDING");
		System.out.println("============================================================");
		VirtualMachine vm01 = this.vcWarehouse.criarVirtualComputerPadrao("vm-pending-01", this.verbose);
		System.out.println(this.gerarFaturamento(vm01));
		this.executar("stop() em PENDING", () -> vm01.stop());
		this.executar("suspend() em PENDING", () -> vm01.suspend());
		this.executar("anexarDisco() em PENDING", () -> vm01.anexarDisco(this.vcWarehouse.criarDiscoExtra(this.verbose)));
		this.executar("start() em PENDING (PENDING -> RUNNING)", () -> vm01.start());
		System.out.println("\tEstado final de " + vm01.getId() + ": " + vm01.getStatus());
		this.executar("terminate() em PENDING (PENDING -> TERMINATED)", () -> vm01.terminate());
		System.out.println("\tEstado final de " + vm01.getId() + ": " + vm01.getStatus());
	}

	public void testarEstadoRunning() {
		
		
		System.out.println("\n============================================================");
		System.out.println("TESTES NO ESTADO: RUNNING");
		System.out.println("============================================================");
		VirtualMachine vm01 =this.vcWarehouse.criarVirtualComputerPadrao("vm-running-01", this.verbose);
		Storage discoExtra = this.vcWarehouse.criarDiscoExtra(this.verbose);
		vm01.start();
		System.out.println(this.gerarFaturamento(vm01));
		
		
		this.executar("start() em RUNNING (idempotência)", () -> vm01.start());
		this.executar("anexarDisco() em RUNNING", () -> vm01.anexarDisco(discoExtra));
		this.executar("stop() em RUNNING (RUNNING -> STOPPED)", () -> vm01.stop());
		System.out.println("\tEstado final de " + vm01.getId() + ": " + vm01.getStatus());

		VirtualMachine vm02 = this.vcWarehouse.criarVirtualComputerPadrao("vm-running-02", this.verbose);
		vm02.start();
		this.executar("suspend() em RUNNING (RUNNING -> SUSPENDED)", () -> vm02.suspend());
		System.out.println("\tEstado final de " + vm02.getId() + ": " + vm02.getStatus());

		VirtualMachine vm03 = this.vcWarehouse.criarVirtualComputerPadrao("vm-running-03", this.verbose);
		vm03.start();
		this.executar("terminate() em RUNNING (RUNNING -> TERMINATED)", () -> vm03.terminate());
		System.out.println("\tEstado final de " + vm03.getId() + ": " + vm03.getStatus());
	}

	public void testarEstadoStopped() {
		System.out.println("\n============================================================");
		System.out.println("TESTES NO ESTADO: STOPPED");
		System.out.println("============================================================");		

		VirtualMachine vm01 = this.vcWarehouse.criarVirtualComputerPadrao("vm-stopped-01", this.verbose);
		Storage discoExtra = this.vcWarehouse.criarDiscoExtra(this.verbose);
		vm01.start();
		vm01.stop();

		System.out.println(this.gerarFaturamento(vm01));;
		this.executar("stop() em STOPPED (não faz nada)", () -> vm01.stop());
		this.executar("suspend() em STOPPED", () -> vm01.suspend());
		this.executar("anexarDisco() em STOPPED (permitido)", () -> vm01.anexarDisco(discoExtra));
		System.out.println(this.gerarFaturamento(vm01));
		this.executar("start() em STOPPED (STOPPED -> RUNNING)", () -> vm01.start());
		System.out.println("\tEstado intermediário de " + vm01.getId() + ": " + vm01.getStatus());
		vm01.stop();
		this.executar("terminate() em STOPPED (STOPPED -> TERMINATED)", () -> vm01.terminate());
		System.out.println("\tEstado final de " + vm01.getId() + ": " + vm01.getStatus());
	}

	public void testarEstadoSuspended() {
		System.out.println("\n============================================================");
		System.out.println("TESTES NO ESTADO: SUSPENDED");
		System.out.println("============================================================");			

		VirtualMachine vm01 = this.vcWarehouse.criarVirtualComputerPadrao("vm-suspended-01", this.verbose);
		Storage discoExtra = this.vcWarehouse.criarDiscoExtra(this.verbose);
		vm01.start();
		vm01.suspend();

		this.executar("suspend() em SUSPENDED (idempotente)", () -> vm01.suspend());
		this.executar("calcularCustoHora() em SUSPENDED", () ->  System.out.println(this.gerarFaturamento(vm01)));
		this.executar("anexarDisco() em SUSPENDED", () -> vm01.anexarDisco(discoExtra));
		this.executar("stop() em SUSPENDED", () -> vm01.stop());
		this.executar("terminate() em SUSPENDED", () -> vm01.terminate());
		this.executar("start() em SUSPENDED (SUSPENDED -> RUNNING)", () -> vm01.start());
		System.out.println("\tEstado final de " + vm01.getId() + ": " + vm01.getStatus());
	}

	public void testarEstadoTerminated() {
		System.out.println("\n============================================================");
		System.out.println("TESTES NO ESTADO: TERMINATED");
		System.out.println("============================================================");				

		VirtualMachine vm01 = this.vcWarehouse.criarVirtualComputerPadrao("vm-terminated-01", this.verbose);
		Storage discoExtra = this.vcWarehouse.criarDiscoExtra(this.verbose);
		vm01.start();
		vm01.terminate();

		System.out.println(this.gerarFaturamento(vm01));
		this.executar("start() em TERMINATED", () -> vm01.start());
		this.executar("stop() em TERMINATED (erro fatal)", () -> vm01.stop());
		this.executar("suspend() em TERMINATED", () -> vm01.suspend());
		this.executar("anexarDisco() em TERMINATED", () -> vm01.anexarDisco(discoExtra));
		this.executar("terminate() em TERMINATED (já destruída)", () -> vm01.terminate());
		System.out.println("\tEstado final de " + vm01.getId() + ": " + vm01.getStatus());
	}

	private String gerarFaturamento(VirtualMachine vm) {
		double custo = vm.calcularCustoHora();
		return String.format(
			"\t[BILLING %s] Estado: %-10s | Custo/hora: US$ %.4f",
			vm.getId(), vm.getStatus(), custo);
	}

	private void executar(String descricao, Runnable acao) {
		System.out.println("-> Testando: " + descricao);
		try {
			acao.run();
		} catch (IllegalStateException ex) {
			System.err.println("   [EXCEÇÃO CAPTURADA] " + ex.getMessage());
		}
	}

	public void run() {
		this.testarEstadoPending();
		this.testarEstadoRunning();
		this.testarEstadoStopped();
		this.testarEstadoSuspended();
		this.testarEstadoTerminated();
	}

	public static void main(String[] args) {
		new ClientVirtualMachine(new AwsVirtualComputerWarehouse()).run();
	}

}
