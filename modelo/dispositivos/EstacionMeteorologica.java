package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Medible;
import modelo.DispositivoAgricola;

/**
 * Estación que mide condiciones meteorológicas
 */
public class EstacionMeteorologica extends DispositivoAgricola implements Medible {
    
    private double temperatura;
    private double presion;
    private double humedad;
    private String ultimaMedicion;
    
    public EstacionMeteorologica(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.temperatura = 25.0;
        this.presion = 1013.0;
        this.humedad = 60.0;
        actualizarMedicion();
    }
    
    @Override
    public String getMedicion() {
        return ultimaMedicion;
    }
    
    @Override
    public String getUnidadMedida() {
        return "°C / hPa / %";
    }
    
    @Override
    public void actualizarMedicion() {
        this.temperatura = 20.0 + Math.random() * 15.0;  // 20-35°C
        this.presion = 990.0 + Math.random() * 40.0;  // 990-1030 hPa
        this.humedad = 40.0 + Math.random() * 50.0;  // 40-90%
        this.ultimaMedicion = String.format("Temp: %.1f°C, Presión: %.0f hPa, Humedad: %.0f%%",
                                           temperatura, presion, humedad);
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Estación Meteorológica";
    }
    
    @Override
    public String getCapacidades() {
        return "Medible (temperatura, presión, humedad)";
    }
}