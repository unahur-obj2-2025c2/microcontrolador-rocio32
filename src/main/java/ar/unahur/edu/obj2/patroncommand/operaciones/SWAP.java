package ar.unahur.edu.obj2.patroncommand.operaciones;

import ar.unahur.edu.obj2.patroncommand.microcontrolador.Programable;

public class SWAP extends Comando{

    @Override
    public void doExecute(Programable micro) {
        Integer a = micro.getAcumuladorA();
        Integer b = micro.getAcumuladorB();
        micro.setAcumuladorA(b);
        micro.setAcumuladorB(a);
    }

}
