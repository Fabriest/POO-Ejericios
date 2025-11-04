package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Accionable;
import interfaces.Registrable;
import modelo.DispositivoAgricola;

/**
 * Dron que riega cultivos Y captura imágenes aéreas
 * Implementa Accionable y Registrable
 */
public class DroneRiego extends DispositivoAgricola implements Accionable, Registrable {
    
    private String estadoRiego;
    private String ultimaImagen;
    private String tipoRegistro;
    
    public DroneRiego(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.estadoRiego = "En tierra";
        this.ultimaImagen = "Sin captura";
        this.tipoRegistro = "Imagen aérea";
    }
    
    // ==================== IMPLEMENTACIÓN DE ACCIONABLE ====================
    
    @Override
    public void ejecutarAccion(String parametro) {
        this.estadoRiego = "Regando en " + parametro;
    }
    
    @Override
    public void detenerAccion() {
        this.estadoRiego = "En tierra";
    }
    
    @Override
    public String getEstadoAccion() {
        return estadoRiego;
    }
    
    // ==================== IMPLEMENTACIÓN DE REGISTRABLE ====================
    
    @Override
    public String capturarDatos() {
        this.ultimaImagen = "Aerea_" + System.currentTimeMillis() + ".jpg";
        return "Imagen capturada desde el aire: " + ultimaImagen;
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
        return "Dron de Riego";
    }
    
    @Override
    public String getCapacidades() {
        return "Accionable (riego aéreo), Registrable (captura aérea)";
    }
}