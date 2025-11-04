package excepciones;
/**
 * Excepción lanzada cuando no se encuentra un dispositivo buscado
 */
public class DispositivoNoEncontradoException extends Exception {
    
    public DispositivoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}