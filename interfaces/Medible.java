package interfaces;

/**
 * Interface para dispositivos que pueden realizar mediciones
 */
public interface Medible {
    
    /**
     * Obtiene la medición actual del dispositivo
     * @return String con la medición
     */
    String getMedicion();
    
    /**
     * Obtiene la unidad de medida utilizada
     * @return String con la unidad (°C, %, etc.)
     */
    String getUnidadMedida();
    
    /**
     * Actualiza la medición del dispositivo (simula nueva lectura)
     */
    void actualizarMedicion();
}