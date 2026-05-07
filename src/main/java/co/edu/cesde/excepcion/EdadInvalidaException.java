package co.edu.cesde.excepcion;

public class EdadInvalidaException extends RuntimeException {

    private final int codigoError;
    public Object getCodigoError;

    public EdadInvalidaException(String mensaje, int codigoError) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    public int getCodigoError(){
        return codigoError;
    }
}
