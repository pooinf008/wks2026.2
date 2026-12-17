package br.edu.ifba.inf011.model.aws;

import br.edu.ifba.inf011.model.Storage;
import br.edu.ifba.inf011.model.TipoCPU;
import br.edu.ifba.inf011.model.TipoMemoria;
import br.edu.ifba.inf011.model.TipoStorage;
import br.edu.ifba.inf011.model.VirtualComputer;
import br.edu.ifba.inf011.model.VirtualComputerWarehouse;
import br.edu.ifba.inf011.model.VirtualMachine;

public class AwsVirtualComputerWarehouse implements VirtualComputerWarehouse{
	
	public VirtualMachine criarVirtualComputerPadrao(String id, Boolean verbose) {
		return new VirtualComputer(id, new AwsCPU(TipoCPU.COMPUTE_OPTIMIZED, 3.6, verbose), 
									   new AwsMemoria(32, TipoMemoria.DDR5, verbose), 
									   new AwsStorage(100, TipoStorage.SSD, 3000, verbose), verbose);
	}
	

	public VirtualMachine criarVirtualComputerAdicional(String id, Boolean verbose) {
		return new VirtualComputer(id, new AwsCPU(TipoCPU.STANDARD, 2.8, verbose), 
									   new AwsMemoria(16, TipoMemoria.DDR4, verbose), 
									   new AwsStorage(100, TipoStorage.SSD, 3000, verbose), verbose);
	}
	
	public Storage criarDiscoExtra(Boolean verbose) {
		return new AwsStorage(500, TipoStorage.NVME, 12000, verbose);
	}
	
	
	public VirtualMachine criarVirtualComputerDW(String id, Boolean verbose) {
		Storage discoDados = new AwsStorage(2048, TipoStorage.NVME, 15000, verbose);
		VirtualComputer vmDW = new VirtualComputer(id,
													  new AwsCPU(TipoCPU.MEMORY_OPTIMIZED, 3.4, verbose),
													  new AwsMemoria(64, TipoMemoria.ECC, verbose),
													  new AwsStorage(100, TipoStorage.SSD, 3000, verbose), verbose);
		vmDW.start();
		vmDW.stop();
		vmDW.anexarDisco(discoDados);
		return vmDW;
	}
	
	


	
	
}
