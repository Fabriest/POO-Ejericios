package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Accionable;
import modelo.DispositivoAgricola;

/**
 * Sistema de riego automatizado
 * Implementa solo la interface Accionable
 */
public class SistemaRiego extends DispositivoAgricola implements Accionable {
    
    private String estadoRiego;
    
    public SistemaRiego(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.estadoRiego = "Inactivo";
    }
    
    // ==================== IMPLEMENTACIÓN DE ACCIONABLE ====================
    
    @Override
    public void ejecutarAccion(String parametro) {
        this.estadoRiego = "Regando en " + parametro;
    }
    
    @Override
    public void detenerAccion() {
        this.estadoRiego = "Detenido";
    }
    
    @Override
    public String getEstadoAccion() {
        return estadoRiego;
    }
    
    // ==================== MÉTODOS ABSTRACTOS ====================
    
    @Override
    public String getTipoDispositivo() {
        return "Sistema de Riego";
    }
    
    @Override
    public String getCapacidades() {
        return "Accionable (control de riego)";
    }
}