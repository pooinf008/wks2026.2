package br.edu.ifba.inf011.model.workloads.decorator;

import br.edu.ifba.inf011.model.workloads.CloudImplementor;

public class AntiDDosDecorator extends CloudImplementorDecorator{
	
	public AntiDDosDecorator(CloudImplementor implementor) {
		super(implementor);
	}

	@Override
	public String alocarVirtualComputer(String nodeName, int vCpus, int ramGb, boolean computeOptimized) {
		String vcName =  super.alocarVirtualComputer(nodeName, vCpus, ramGb, computeOptimized);
		System.out.println("SecOps (Anti-DDoS): Habilitando escudo de mitigação de tráfego L3/L4 para a instância '" + vcName + "'.");
		return vcName;
	}	

}
