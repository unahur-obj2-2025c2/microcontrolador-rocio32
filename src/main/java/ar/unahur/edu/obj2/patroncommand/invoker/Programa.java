package ar.unahur.edu.obj2.patroncommand.invoker;

import java.util.ArrayList;
import java.util.List;

import ar.unahur.edu.obj2.patroncommand.microcontrolador.Programable;
import ar.unahur.edu.obj2.patroncommand.operaciones.ADD;
import ar.unahur.edu.obj2.patroncommand.operaciones.LOD;
import ar.unahur.edu.obj2.patroncommand.operaciones.LODV;
import ar.unahur.edu.obj2.patroncommand.operaciones.NOP;
import ar.unahur.edu.obj2.patroncommand.operaciones.Operable;
import ar.unahur.edu.obj2.patroncommand.operaciones.STR;
import ar.unahur.edu.obj2.patroncommand.operaciones.SWAP;

public class Programa {
    private List<Operable> operaciones = new ArrayList<>();

    public void agregarOperacionADD(){
        operaciones.add(new ADD());
    }

    public void agregarOperacionLOD(Integer valor){
        operaciones.add(new LOD(valor));
    }

    public void agregarOperacionLODV(Integer valor){
        this.operaciones.add(new LODV(valor));
    }
    public void agregarOperacionNOP(){
        this.operaciones.add(new NOP());
    }

    public void agregarOperacionSTR(Integer valor){
        this.operaciones.add(new STR(valor));
    }

    public void agregarOperacionSWAP(){
        this.operaciones.add(new SWAP());
    }

    public void run(Programable micro){
        micro.run(operaciones);
    }

    public void vaciarLista(){
        operaciones.clear();
    }
}
