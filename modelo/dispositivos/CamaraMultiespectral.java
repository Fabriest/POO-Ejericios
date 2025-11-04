package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Registrable;
import modelo.DispositivoAgricola;

/**
 * Cámara que captura imágenes multiespectrales
 * Implementa solo la interface Registrable
 */
public class CamaraMultiespectral extends DispositivoAgricola implements Registrable {
    
    private String ultimaCaptura;
    private String tipoRegistro;
    
    public CamaraMultiespectral(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.ultimaCaptura = "Sin captura";
        this.tipoRegistro = "Imagen multiespectral";
    }
    
    // ==================== IMPLEMENTACIÓN DE REGISTRABLE ====================
    
    @Override
    public String capturarDatos() {
        this.ultimaCaptura = "Imagen_" + System.currentTimeMillis() + ".jpg";
        return "Captura realizada: " + ultimaCaptura;
    }
    
    @Override
    public String getUltimoRegistro() {
        return ultimaCaptura;
    }
    
    @Override
    public String getTipoRegistro() {
        return tipoRegistro;
    }
    
    // ==================== MÉTODOS ABSTRACTOS ====================
    
    @Override
    public String getTipoDispositivo() {
        return "Cámara Multiespectral";
    }
    
    @Override
    public String getCapacidades() {
        return "Registrable (captura de imágenes multiespectrales)";
    }
}