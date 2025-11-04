package interfaces;

/**
 * Interface para dispositivos que pueden ejecutar acciones
 */
public interface Accionable {
    
    /**
     * Ejecuta una acción específica
     * @param parametro Parámetro de la acción (ej: "zona_norte", "abrir")
     */
    void ejecutarAccion(String parametro);
    
    /**
     * Detiene la acción en curso
     */
    void detenerAccion();
    
    /**
     * Obtiene el estado actual de la acción
     * @return String describiendo el estado
     */
    String getEstadoAccion();
}