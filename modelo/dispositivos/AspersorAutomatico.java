package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Accionable;
import modelo.DispositivoAgricola;

/**
 * Aspersor con control automático
 */
public class AspersorAutomatico extends DispositivoAgricola implements Accionable {
    
    private String estadoAspersor;
    
    public AspersorAutomatico(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.estadoAspersor = "Inactivo";
    }
    
    @Override
    public void ejecutarAccion(String parametro) {
        this.estadoAspersor = "Asperjando " + parametro;
    }
    
    @Override
    public void detenerAccion() {
        this.estadoAspersor = "Detenido";
    }
    
    @Override
    public String getEstadoAccion() {
        return estadoAspersor;
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Aspersor Automático";
    }
    
    @Override
    public String getCapacidades() {
        return "Accionable (control de aspersión)";
    }
}