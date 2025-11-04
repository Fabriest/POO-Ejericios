package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Medible;
import modelo.DispositivoAgricola;

/**
 * Sensor simple de temperatura
 */
public class SensorTemperatura extends DispositivoAgricola implements Medible {
    
    private double temperatura;
    private String ultimaMedicion;
    
    public SensorTemperatura(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.temperatura = 25.0;
        actualizarMedicion();
    }
    
    @Override
    public String getMedicion() {
        return ultimaMedicion;
    }
    
    @Override
    public String getUnidadMedida() {
        return "°C";
    }
    
    @Override
    public void actualizarMedicion() {
        this.temperatura = 18.0 + Math.random() * 20.0;  // 18-38°C
        this.ultimaMedicion = String.format("%.1f°C", temperatura);
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Sensor de Temperatura";
    }
    
    @Override
    public String getCapacidades() {
        return "Medible (temperatura ambiente)";
    }
}