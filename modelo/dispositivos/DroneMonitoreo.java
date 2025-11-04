package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Medible;
import interfaces.Registrable;
import modelo.DispositivoAgricola;

/**
 * Dron que toma mediciones con sensores Y captura imágenes
 * Implementa Medible y Registrable
 */
public class DroneMonitoreo extends DispositivoAgricola implements Medible, Registrable {
    
    private String datosRecolectados;
    private String ultimaImagen;
    private String ultimaMedicion;
    private String tipoRegistro;
    
    public DroneMonitoreo(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.datosRecolectados = "Sin datos";
        this.ultimaImagen = "Sin captura";
        this.tipoRegistro = "Imagen con telemetría";
        actualizarMedicion();
    }
    
    // ==================== IMPLEMENTACIÓN DE MEDIBLE ====================
    
    @Override
    public String getMedicion() {
        return ultimaMedicion;
    }
    
    @Override
    public String getUnidadMedida() {
        return "Multi-sensor";
    }
    
    @Override
    public void actualizarMedicion() {
        double temp = 20.0 + Math.random() * 15.0;
        double humedad = 40.0 + Math.random() * 50.0;
        this.ultimaMedicion = String.format("Temp: %.1f°C, Hum: %.0f%%", temp, humedad);
    }
    
    // ==================== IMPLEMENTACIÓN DE REGISTRABLE ====================
    
    @Override
    public String capturarDatos() {
        this.ultimaImagen = "Monitoreo_" + System.currentTimeMillis() + ".jpg";
        return "Captura con telemetría: " + ultimaImagen;
    }
    
    @Override
    public String getUltimoRegistro() {
        return ultimaImagen;
    }
    
    @Override
    public String getTipoRegistro() {
        return tipoRegistro;
    }
    
    // ==================== MÉTODOS ABSTRACTOS ====================
    
    @Override
    public String getTipoDispositivo() {
        return "Dron de Monitoreo";
    }
    
    @Override
    public String getCapacidades() {
        return "Medible (sensores multi-espectro), Registrable (captura con datos)";
    }
}