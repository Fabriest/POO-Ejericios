package excepciones;

/**
 * Excepción lanzada cuando los datos de un dispositivo son inválidos
 */
public class DatosInvalidosException extends Exception {
    
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}