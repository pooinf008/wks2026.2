package br.edu.ifba.inf011.model.aws;

import br.edu.ifba.inf011.model.Memoria;
import br.edu.ifba.inf011.model.TipoMemoria;

public class AwsMemoria implements Memoria {

    private int ramGb;
    private TipoMemoria tipo;
    private boolean verbose;

    public AwsMemoria(int ramGb, TipoMemoria tipo) {
        this(ramGb, tipo, Boolean.TRUE);
    }
    
    public AwsMemoria(int ramGb, TipoMemoria tipo, boolean verbose) {
        this.ramGb = ramGb;
        this.tipo = tipo;
        this.verbose = verbose;        
    }    

    @Override
    public int getRamGb() {
        return this.ramGb;
    }

    @Override
    public TipoMemoria getTipo() {
        return this.tipo;
    }

    @Override
    public void allocate() {
    	if(verbose)
	        System.out.println(String.format(
	            "\tAWS RAM Allocation: Bloco de memória de %dGB [%s] provisionado na zona de disponibilidade.", 
	            this.ramGb, this.tipo.getDescricao()));
    }
}