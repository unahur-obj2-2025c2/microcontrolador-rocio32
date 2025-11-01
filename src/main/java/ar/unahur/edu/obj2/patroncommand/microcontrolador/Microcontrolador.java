package ar.unahur.edu.obj2.patroncommand.microcontrolador;

import java.util.Arrays;
import java.util.List;

import ar.unahur.edu.obj2.patroncommand.excepciones.FueraDeRango;
import ar.unahur.edu.obj2.patroncommand.operaciones.Operable;

public class Microcontrolador implements Programable{
    private Integer A;
    private Integer B;
    private Integer programCounter;
    private List<Integer> memoria = Arrays.asList(new Integer[1024]);

    public Microcontrolador(){
        this.reset();
    }


    @Override
    public void run(List<Operable> operaciones) {
        operaciones.forEach(o -> o.execute(this));
        
        
        
        
        
        
        
        
        // error = false;
        // if (!error && this.contador < operaciones.size()){
        //     Operable operacion = operaciones.get(contador);
        //     try{
        //         operacion.execute(this);
        //         this.incProgramCounter();
        //     }catch (Exception e){
        //         System.out.println(e.getMessage());
        //         error = true;
        //     }

        // }

    }

    @Override
    public void incProgramCounter() {
        this.programCounter++;
    }

    @Override
    public Integer getProgramCounter() {
        return this.programCounter;
    }

    @Override
    public void setAcumuladorA(Integer value) {
        this.A = value;
    }

    @Override
    public Integer getAcumuladorA() {
        return this.A;
    }

    @Override
    public void setAcumuladorB(Integer value) {
       this.B = value;
    }

    @Override
    public Integer getAcumuladorB() {
        return this.B;
    }

    @Override
    public void setAddr(Integer addr) {
        if(addr < 0 || addr > 1023){
            throw new FueraDeRango();
        }
        memoria.set(addr, A) ;
    }
        

    @Override
    public Integer getAddr(Integer addr) {
        if(addr < 0 || addr > 1023){
            throw new FueraDeRango();
    }
        return memoria.get(addr);
    }

    @Override
    public void reset() {
        this.A = 0;
        this.B = 0;
        this.programCounter = 0;
        memoria = Arrays.asList(new Integer[1024]);
    }

}
