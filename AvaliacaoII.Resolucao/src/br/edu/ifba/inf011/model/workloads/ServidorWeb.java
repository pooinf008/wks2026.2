package br.edu.ifba.inf011.model.workloads;

public class ServidorWeb {
	
	protected CloudImplementor implementor;
	
	public ServidorWeb(CloudImplementor implementor) {
		this.implementor = implementor;
	}
	
	public void deploy() {
        System.out.println("Orquestrando Servidor Web...");
        String webNode = this.implementor.alocarVirtualComputer("Web-Frontend", 4, 8, false);
        String osDisk = this.implementor.provisionarStorage("OS-Disk", 50, "STANDARD");
        this.implementor.conectarStorageVC(webNode, osDisk);
        this.implementor.configurarRegrasFirewall(webNode, "80, 443", "0.0.0.0/0");
        this.implementor.ajustarBalanceamentoCarga("Web-LB", webNode);
    }	

	
}
