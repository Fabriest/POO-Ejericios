package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Accionable;
import interfaces.Medible;
import modelo.DispositivoAgricola;

/**
 * Válvula que controla flujo de agua Y mide caudal
 * Implementa Medible y Accionable
 */
public class ValvulaInteligente extends DispositivoAgricola implements Medible, Accionable {
    
    private double caudalActual;
    private String estadoValvula;
    private String ultimaMedicion;
    
    public ValvulaInteligente(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.caudalActual = 0.0;
        this.estadoValvula = "Cerrada";
        actualizarMedicion();
    }
    
    // ==================== IMPLEMENTACIÓN DE MEDIBLE ====================
    
    @Override
    public String getMedicion() {
        return ultimaMedicion;
    }
    
    @Override
    public String getUnidadMedida() {
        return "L/min";
    }
    
    @Override
    public void actualizarMedicion() {
        if (estadoValvula.contains("Abierta")) {
            this.caudalActual = 10.0 + Math.random() * 40.0;  // 10-50 L/min
        } else {
            this.caudalActual = 0.0;
        }
        this.ultimaMedicion = String.format("%.1f L/min", caudalActual);
    }
    
    // ==================== IMPLEMENTACIÓN DE ACCIONABLE ====================
    
    @Override
    public void ejecutarAccion(String parametro) {
        this.estadoValvula = "Abierta (" + parametro + ")";
        actualizarMedicion();
    }
    
    @Override
    public void detenerAccion() {
        this.estadoValvula = "Cerrada";
        actualizarMedicion();
    }
    
    @Override
    public String getEstadoAccion() {
        return estadoValvula;
    }
    
    // ==================== MÉTODOS ABSTRACTOS ====================
    
    @Override
    public String getTipoDispositivo() {
        return "Válvula Inteligente";
    }
    
    @Override
    public String getCapacidades() {
        return "Medible (caudal de agua), Accionable (control de válvula)";
    }
}