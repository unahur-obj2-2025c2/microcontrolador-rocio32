package ar.unahur.edu.obj2.patroncommand;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.unahur.edu.obj2.patroncommand.invoker.Programa;
import ar.unahur.edu.obj2.patroncommand.microcontrolador.Microcontrolador;
import ar.unahur.edu.obj2.patroncommand.microcontrolador.Programable;

public class PCTest {

    private Programa p = new Programa();
    private Programable micro = new Microcontrolador();

    @BeforeEach
    void setUp(){
        p.vaciarLista();
        micro.reset();
    }
    
    @Test
    void hacerAvanzar3PosicionesElPC() {
        p.agregarOperacionNOP();
        p.agregarOperacionNOP();
        p.agregarOperacionNOP();
        p.run(micro);
        assertEquals(3, micro.getProgramCounter());
    }

    @Test
    void sumar20Mas17(){
        p.agregarOperacionLODV(20);
        p.agregarOperacionSWAP();
        p.agregarOperacionLODV(17);
        p.agregarOperacionADD();
        p.run(micro);
        // Después de ejecutar las operaciones, el acumulador A debe tener 20 + 17 = 37
        assertEquals(37, micro.getAcumuladorA());
    }
}
