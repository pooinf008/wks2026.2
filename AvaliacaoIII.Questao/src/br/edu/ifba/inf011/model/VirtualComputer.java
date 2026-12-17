package br.edu.ifba.inf011.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VirtualComputer implements VirtualMachine {

	private String id;
	private StatusVirtualMachine status;
	private CPU cpu;
	private Memoria memoria;
	private List<Storage> discos;
	private boolean verbose; 

	public VirtualComputer(String id, CPU cpu, Memoria memoria) {
		this(id, cpu, memoria, null);
	}

	public VirtualComputer(String id, CPU cpu, Memoria memoria, Storage discoPrincipal) {
		this(id, cpu, memoria, discoPrincipal, Boolean.TRUE);
	}
	
	public VirtualComputer(String id, CPU cpu, Memoria memoria, Storage discoPrincipal, boolean verbose) {
		this.id = id;
		this.cpu = cpu;
		this.memoria = memoria;
		this.discos = new ArrayList<Storage>();
		this.verbose = verbose;
		if (discoPrincipal != null) {
			this.discos.add(discoPrincipal);
		}
		this.status = StatusVirtualMachine.PENDING;
		this.echo("\t[VM " + this.id + "] Instância criada em estado PENDING (aguardando provisionamento).");
	}
	
	private void echo(String mensagem) {
		if(this.verbose)
			System.out.println(mensagem);		
	}
	

	@Override
	public void start() {
		if (this.status == StatusVirtualMachine.PENDING) {
			this.echo("\t[VM " + this.id + "] Concluindo provisionamento da instância...");
			this.memoria.allocate();
			for (Storage disco : this.discos) {
				disco.attach();
			}
			this.cpu.start();
			this.status = StatusVirtualMachine.RUNNING;
			this.echo("\t[VM " + this.id + "] Transição: PENDING -> RUNNING.");
		}else if (this.status == StatusVirtualMachine.RUNNING)
			this.echo("\t[VM " + this.id + "] Aviso: a instância já está em execução (RUNNING). Nenhuma ação executada.");
		else if (this.status == StatusVirtualMachine.STOPPED) {
			this.echo("\t[VM " + this.id + "] Reiniciando instância a partir do estado STOPPED...");
			this.memoria.allocate();
			this.cpu.start();
			this.status = StatusVirtualMachine.RUNNING;
			this.echo("\t[VM " + this.id + "] Transição: STOPPED -> RUNNING.");
		} else if (this.status == StatusVirtualMachine.SUSPENDED) {
			this.echo("\t[VM " + this.id + "] Restaurando imagem da RAM e retomando execução a partir da hibernação...");
			this.cpu.start();
			this.status = StatusVirtualMachine.RUNNING;
			this.echo("[VM " + this.id + "] Transição: SUSPENDED -> RUNNING.");
		} else if (this.status == StatusVirtualMachine.TERMINATED)
			throw new IllegalStateException("[VM " + this.id + "] Erro fatal: não é possível iniciar uma instância destruída (TERMINATED).");
		else
			throw new IllegalStateException("[VM " + this.id + "] Erro: estado inválido ou desconhecido ao executar start(): " + this.status);
	}

	@Override
	public void stop() {
		switch (this.status) {
			case StatusVirtualMachine.PENDING:
				throw new IllegalStateException("\t[VM " + this.id + "] Operação negada: não é possível desligar a instância durante o provisionamento (PENDING).");
			case StatusVirtualMachine.RUNNING:
				this.echo("\t[VM " + this.id + "] Desligando instância. Liberando CPU e RAM; volumes de disco preservados.");
				this.status = StatusVirtualMachine.STOPPED;
				this.echo("\t[VM " + this.id + "] Transição: RUNNING -> STOPPED.");
				break;
			case StatusVirtualMachine.STOPPED:
				this.echo("\t[VM " + this.id + "] A instância já está parada (STOPPED). Nenhuma ação executada.");
				break;
			case StatusVirtualMachine.TERMINATED:
				throw new IllegalStateException("[VM " + this.id + "] Erro fatal: não é possível desligar uma instância já destruída (TERMINATED).");
			default:
				throw new IllegalStateException("[VM " + this.id + "] Erro inesperado em stop(): estado não tratado -> " + this.status);
		}
	}

	@Override
	public void terminate() {
		if (this.status == StatusVirtualMachine.PENDING) {
			this.echo("\t[VM " + this.id + "] Cancelando provisionamento e liberando recursos alocados.");
			this.discos.clear();
			this.status = StatusVirtualMachine.TERMINATED;
			this.echo("\t[VM " + this.id + "] Transição: PENDING -> TERMINATED.");
		} else if (this.status == StatusVirtualMachine.RUNNING) {
			this.echo("\t[VM " + this.id + "] Encerrando execução à força, desalocando CPU/RAM e destruindo volumes.");
			this.discos.clear();
			this.status = StatusVirtualMachine.TERMINATED;
			this.echo("\t[VM " + this.id + "] Transição: RUNNING -> TERMINATED.");
		} else if (this.status == StatusVirtualMachine.STOPPED) {
			this.echo("\t[VM " + this.id + "] Removendo discos persistentes e destruindo instância permanentemente.");
			this.discos.clear();
			this.status = StatusVirtualMachine.TERMINATED;
			this.echo("\t[VM " + this.id + "] Transição: STOPPED -> TERMINATED.");
		} else if (this.status == StatusVirtualMachine.TERMINATED)
			this.echo("\t[VM " + this.id + "] Aviso: a instância já se encontra destruída (TERMINATED).");
		// TODO: Estado SUSPENDED esquecido nesta condicional
		else
			throw new IllegalStateException("[VM " + this.id + "] Erro inesperado em terminate(): estado não tratado -> " + this.status);
	}

	@Override
	public void anexarDisco(Storage disco) {
		if (disco == null)
			throw new IllegalArgumentException("O volume de disco não pode ser nulo.");

		if (this.status == StatusVirtualMachine.STOPPED) {
			disco.attach();
			this.discos.add(disco);
			this.echo("[VM " + this.id + "] Volume anexado com sucesso à instância em STOPPED. Total de discos: " + this.discos.size());
		} else if (this.status == StatusVirtualMachine.PENDING)
			throw new IllegalStateException("[VM " + this.id + "] Operação negada: não é possível anexar disco enquanto a instância está em PENDING.");
		else if (this.status == StatusVirtualMachine.RUNNING)
			throw new IllegalStateException("[VM " + this.id + "] Operação negada: anexarDisco() só é permitido quando a instância está em STOPPED (estado atual: RUNNING).");
		else if (this.status == StatusVirtualMachine.TERMINATED)
			throw new IllegalStateException("[VM " + this.id + "] Erro fatal: não é possível anexar disco a uma instância destruída (TERMINATED).");
		// TODO: Estado SUSPENDED esquecido nesta condicional
		else
			throw new IllegalStateException("[VM " + this.id + "] Erro inesperado em anexarDisco(): estado não tratado -> " + this.status);
	}

	@Override
	public void suspend() {
		switch (this.status) {
			case StatusVirtualMachine.RUNNING:
				this.echo("\t[VM " + this.id + "] Hibernando instância: salvando conteúdo da RAM em disco e pausando CPU.");
				this.status = StatusVirtualMachine.SUSPENDED;
				this.echo("\t[VM " + this.id + "] Transição: RUNNING -> SUSPENDED.");
				break;
			case StatusVirtualMachine.SUSPENDED:
				this.echo("\t[VM " + this.id + "] A instância já está em hibernação (SUSPENDED). Nenhuma ação executada.");
				break;
			case StatusVirtualMachine.PENDING:
			case StatusVirtualMachine.STOPPED:
				throw new IllegalStateException("[VM " + this.id + "] Operação negada: só é possível hibernar (suspend) uma instância em RUNNING (estado atual: " + this.status + ").");
			case StatusVirtualMachine.TERMINATED:
				throw new IllegalStateException("[VM " + this.id + "] Erro fatal: não é possível hibernar uma instância destruída (TERMINATED).");
			default:
				throw new IllegalStateException("[VM " + this.id + "] Erro inesperado em suspend(): estado não tratado -> " + this.status);
		}
	}

	@Override
	public double calcularCustoHora() {
		double custoCpu = this.cpu.getClockSpeedGhz() * 0.15;
		double custoMemoria = this.memoria.getRamGb() * 0.02;
		double custoStorage = 0.0;
		for (Storage disco : this.discos) {
			custoStorage += disco.getCapacity() * 0.0005;
		}

		switch (this.status) {
			case StatusVirtualMachine.PENDING:
				return 0.0;
			case StatusVirtualMachine.RUNNING:
				return custoCpu + custoMemoria + custoStorage;
			case StatusVirtualMachine.STOPPED:
				return custoStorage; 
			case StatusVirtualMachine.TERMINATED:
				return 0.0;
			default:
				// TODO: Estado SUSPENDED esquecido nesta condicional
				throw new IllegalStateException("[VM " + this.id + "] Erro de faturamento: estado não reconhecido -> " + this.status);
		}
	}
	
	@Override
	public String getId() {
		return this.id;
	}

	@Override
	public StatusVirtualMachine getStatus() {
		return this.status;
	}
	
	public CPU getCpu() {
		return this.cpu;
	}

	public Memoria getMemoria() {
		return this.memoria;
	}

	public List<Storage> getDiscos() {
		return Collections.unmodifiableList(this.discos);
	}

}
