package modelo.dispositivos;

import excepciones.DatosInvalidosException;
import interfaces.Registrable;
import modelo.DispositivoAgricola;

/**
 * Dispositivo que registra y almacena datos históricos
 */
public class DataLogger extends DispositivoAgricola implements Registrable {
    
    private String datosAlmacenados;
    private String tipoRegistro;
    
    public DataLogger(String id, String nombre, String fabricante, double consumo) 
            throws DatosInvalidosException {
        super(id, nombre, fabricante, consumo);
        this.datosAlmacenados = "Sin datos";
        this.tipoRegistro = "Log de datos";
    }
    
    @Override
    public String capturarDatos() {
        this.datosAlmacenados = "Log_" + System.currentTimeMillis() + ".txt";
        return "Datos registrados: " + datosAlmacenados;
    }
    
    @Override
    public String getUltimoRegistro() {
        return datosAlmacenados;
    }
    
    @Override
    public String getTipoRegistro() {
        return tipoRegistro;
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Data Logger";
    }
    
    @Override
    public String getCapacidades() {
        return "Registrable (almacenamiento de datos históricos)";
    }
}