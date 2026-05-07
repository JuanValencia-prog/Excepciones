package co.edu.cesde.excepcion;


public class Main {
    public static void main(String[] args) {

        ValidacionService servicio = new ValidacionService();

        System.out.println("============= CAPTURA GENERICA ===============");
        capturarGenerico(servicio);

        System.out.println("============= CAPTURA Especifica ===============");
        capturarEspecifico(servicio);

        System.out.println("============= CAPTURA Personalizada ===============");
        capturarConExcepcionPersonalizada(servicio);


    }

    static void capturarGenerico(ValidacionService servicio){
        try {
            servicio.validarEdad(-5);
        } catch (Exception e) {
            System.out.println("[GENERICO] Ocurrio un error: " + e.getMessage());
        }

        try {
            servicio.validarNombre(null);
        } catch (Exception e) {
            System.out.println("[GENERICO] Ocurrio un error: " + e.getMessage());
        }
    }

    static void capturarEspecifico(ValidacionService servicio) {
        try {
            servicio.validarEdad(-5);
        }catch (NullPointerException e) {
            System.out.println("[ESPECIFICO] El valor era nulo.");
        }catch (IllegalArgumentException e){
            System.out.println("[ESPECIFICO] Argumneto invalido: " + e.getMessage());
        }

        try {
            servicio.validarNombre(null);
        } catch (NullPointerException e) {
            System.out.println("[ESPECIFICO] El nombre era nulo. Mensaje: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("[ESPECIFICO] Nombre con formato invalido: " + e.getMessage());
        }
    }

    static void capturarConExcepcionPersonalizada(ValidacionService servicio) {
        try {
            servicio .validarEdadConExcepcionPersonalizada(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("[PERSONALIZADA] Error de edad: " + e.getMessage() + " Codigo: " + e.getCodigoError());
        }

        try {
            servicio.validarEdadConExcepcionPersonalizada(200);
        } catch (EdadInvalidaException e) {
            System.out.println("Error de negocio capturado!");
            System.out.println("   Mensaje      : " + e.getMessage());
            System.out.println("    Codigo      : " + e.getCodigoError());

            if (e.getCodigoError() == 1001) {
                System.out.println("    -> Accion: rechazar registro por edad negativa");
            } else if (e.getCodigoError() == 1002) {
                System.out.println("    -> Accion: rechazar registro por edad irreal");
            }
        }

        try {
            servicio.validarEdadConExcepcionPersonalizada(25);
        }catch (EdadInvalidaException e){
            System.out.println("Esto no se ejecuta porque la edad es valida.");
        }
    }

}