package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Medible;
import modelo.DispositivoAgricola;

/**
 * Sensor que mide pH y humedad del suelo
 * Implementa solo la interface Medible
 */
public class SensorSuelo extends DispositivoAgricola implements Medible {
    
    private double nivelPH;
    private double humedadSuelo;
    private String ultimaMedicion;
    
    public SensorSuelo(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.nivelPH = 7.0;  // pH neutro inicial
        this.humedadSuelo = 50.0;  // 50% humedad inicial
        actualizarMedicion();
    }
    
    // ==================== IMPLEMENTACIÓN DE MEDIBLE ====================
    
    @Override
    public String getMedicion() {
        return ultimaMedicion;
    }
    
    @Override
    public String getUnidadMedida() {
        return "pH (0-14) / % humedad";
    }
    
    @Override
    public void actualizarMedicion() {
        // Simula tomar nueva medición con valores aleatorios
        this.nivelPH = 6.0 + Math.random() * 2.0;  // 6.0 a 8.0
        this.humedadSuelo = 40.0 + Math.random() * 40.0;  // 40% a 80%
        this.ultimaMedicion = String.format("pH: %.2f, Humedad: %.1f%%", 
                                           nivelPH, humedadSuelo);
    }
    
    // ==================== MÉTODOS ABSTRACTOS ====================
    
    @Override
    public String getTipoDispositivo() {
        return "Sensor de Suelo";
    }
    
    @Override
    public String getCapacidades() {
        return "Medible (pH y humedad del suelo)";
    }
}