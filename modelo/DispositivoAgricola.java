package modelo;

import excepciones.DatosInvalidosException;

/**
 * Clase abstracta base para todos los dispositivos agrícolas
 * Implementa Comparable para permitir ordenamiento por consumo eléctrico
 */
public abstract class DispositivoAgricola implements Comparable<DispositivoAgricola> {
    
    // Atributos protegidos (accesibles por las clases hijas)
    protected String id;
    protected String nombre;
    protected String fabricante;
    protected double consumoElectrico;
    protected boolean activo;
    
    /**
     * Constructor de la clase base
     * @param id Identificador único del dispositivo
     * @param nombre Nombre descriptivo
     * @param fabricante Marca o fabricante
     * @param consumoElectrico Consumo en Watts
     * @throws DatosInvalidosException Si los datos no son válidos
     */
    public DispositivoAgricola(String id, String nombre, String fabricante, 
                               double consumoElectrico) throws DatosInvalidosException {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.activo = true;
        
        validarDatos();
    }
    
    /**
     * Valida que los datos del dispositivo sean correctos
     * @throws DatosInvalidosException Si hay datos inválidos
     */
    protected void validarDatos() throws DatosInvalidosException {
        if (id == null || id.trim().isEmpty()) {
            throw new DatosInvalidosException("El ID no puede estar vacío");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException("El nombre no puede estar vacío");
        }
        if (fabricante == null || fabricante.trim().isEmpty()) {
            throw new DatosInvalidosException("El fabricante no puede estar vacío");
        }
        if (consumoElectrico < 0) {
            throw new DatosInvalidosException("El consumo eléctrico no puede ser negativo");
        }
    }
    
    // ==================== GETTERS ====================
    
    public String getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getFabricante() {
        return fabricante;
    }
    
    public double getConsumoElectrico() {
        return consumoElectrico;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    // ==================== SETTERS ====================
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    // ==================== MÉTODOS ABSTRACTOS ====================
    
    /**
     * Cada dispositivo debe indicar su tipo
     * @return String con el tipo de dispositivo
     */
    public abstract String getTipoDispositivo();
    
    /**
     * Cada dispositivo debe listar sus capacidades
     * @return String describiendo las capacidades
     */
    public abstract String getCapacidades();
    
    // ==================== COMPARABLE ====================
    
    /**
     * Compara dispositivos por consumo eléctrico (menor a mayor)
     */
    @Override
    public int compareTo(DispositivoAgricola otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }
    
    // ==================== OVERRIDE OBJECT ====================
    
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%.2fW) - %s",
            id,
            getTipoDispositivo(),
            nombre,
            consumoElectrico,
            activo ? "ACTIVO" : "INACTIVO"
        );
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DispositivoAgricola otro = (DispositivoAgricola) obj;
        return this.id.equals(otro.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}