package co.edu.cesde.excepcion;


public class ValidacionService {

    public void validarEdad(int edad) {
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Edad invalida: " + edad + ". Debe estar entre 0 a 120");
        }
        System.out.println("Edad valida: " + edad);
    }

    public void validarNombre(String nombre) {
        if (nombre == null) {
            throw new NullPointerException("El nombre no puede ser nulo.");
        }
        if (nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        System.out.println("Nombre valido: " + nombre);
    }

    public void validarEdadConExcepcionPersonalizada(int edad) {
        if (edad < 0) {
            throw new EdadInvalidaException("Edad negativa no permitida: " + edad, 1001);
        }
        if (edad > 120) {
            throw new EdadInvalidaException("Edad demasiado alta: " + edad, 1002);
        }
        System.out.println("Edad valida: " + edad);
    }
}