package ar.unahur.edu.obj2.patroncommand.excepciones;

public class FueraDeRango extends RuntimeException {
    public FueraDeRango() {
        super("Direccion fuera de rango");
    }
}



