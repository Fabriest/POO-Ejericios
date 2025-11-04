package excepciones;

/**
 * Excepción lanzada cuando se intenta usar una capacidad no implementada
 */
public class OperacionNoSoportadaException extends Exception {
    
    public OperacionNoSoportadaException(String mensaje) {
        super(mensaje);
    }
}