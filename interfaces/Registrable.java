package interfaces;

/**
 * Interface para dispositivos que pueden capturar y registrar datos
 */
public interface Registrable {
    
    /**
     * Captura nuevos datos
     * @return String con confirmación de la captura
     */
    String capturarDatos();
    
    /**
     * Obtiene el último registro capturado
     * @return String con el último dato registrado
     */
    String getUltimoRegistro();
    
    /**
     * Obtiene el tipo de registro que maneja
     * @return String con el tipo (imagen, log, etc.)
     */
    String getTipoRegistro();
}