package ar.unahur.edu.obj2.patroncommand.operaciones;

import ar.unahur.edu.obj2.patroncommand.microcontrolador.Programable;

public class LODV extends Comando{
    private Integer valor;
    
    public LODV(Integer valor) {
        this.valor = valor;
    }

    @Override
    public void doExecute(Programable micro) {
        micro.setAcumuladorA(valor);
    }

}
