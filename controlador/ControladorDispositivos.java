package controlador;

import excepciones.DatosInvalidosException;
import excepciones.DispositivoNoEncontradoException;
import interfaces.*;
import java.util.ArrayList;
import java.util.List;
import modelo.DispositivoAgricola;
import modelo.dispositivos.*;

/**
 * Controlador principal del sistema (MVC)
 * Gestiona la lista polimórfica única y coordina operaciones
 */
public class ControladorDispositivos {
    
    // LA LISTA POLIMÓRFICA ÚNICA
    private List<DispositivoAgricola> dispositivos;
    
    // Gestores especializados (Composición)
    private GestorBusqueda gestorBusqueda;
    private GestorOrdenamiento gestorOrdenamiento;
    
    /**
     * Constructor: inicializa la lista y los gestores
     */
    public ControladorDispositivos() {
        this.dispositivos = new ArrayList<>();
        this.gestorBusqueda = new GestorBusqueda();
        this.gestorOrdenamiento = new GestorOrdenamiento();
        inicializarCatalogo();
    }
    
    /**
     * Carga inicial del catálogo con 10 dispositivos diversos
     * Este método se ejecuta automáticamente al crear el controlador
     */
    public void inicializarCatalogo() {
        try {
            // ========== DISPOSITIVOS SOLO MEDIBLES ==========
            agregarDispositivo(new SensorSuelo(
                "SENS-001", 
                "Sensor pH Sector A", 
                "TechAgro", 
                5.5
            ));
            
            agregarDispositivo(new EstacionMeteorologica(
                "METEO-001", 
                "Estación Central", 
                "WeatherPro", 
                45.0
            ));
            
            agregarDispositivo(new SensorTemperatura(
                "TEMP-001", 
                "Termómetro Invernadero 1", 
                "TempTech", 
                3.2
            ));
            
            // ========== DISPOSITIVOS SOLO ACCIONABLES ==========
            agregarDispositivo(new SistemaRiego(
                "RIEGO-001", 
                "Sistema Goteo Sector B", 
                "IrrigaTech", 
                120.0
            ));
            
            agregarDispositivo(new AspersorAutomatico(
                "ASPER-001", 
                "Aspersor Zona Norte", 
                "WaterSys", 
                85.0
            ));
            
            // ========== DISPOSITIVOS SOLO REGISTRABLES ==========
            agregarDispositivo(new CamaraMultiespectral(
                "CAM-001", 
                "Cámara Espectral Principal", 
                "ImageTech", 
                15.0
            ));
            
            agregarDispositivo(new DataLogger(
                "LOG-001", 
                "Logger Histórico Central", 
                "DataSys", 
                8.0
            ));
            
            // ========== DISPOSITIVOS CON MÚLTIPLES CAPACIDADES ==========
            agregarDispositivo(new ValvulaInteligente(
                "VALV-001", 
                "Válvula Principal A", 
                "SmartFlow", 
                25.0
            ));
            
            agregarDispositivo(new DroneRiego(
                "DRON-001", 
                "Dron Riego Automático", 
                "AgroFlyer", 
                200.0
            ));
            
            agregarDispositivo(new DroneMonitoreo(
                "DRON-002", 
                "Dron Monitoreo Cultivos", 
                "SkyWatch", 
                180.0
            ));
            
        } catch (DatosInvalidosException e) {
            // En caso de error, se maneja internamente
            // La vista no debe mostrar esto (solo para logs del sistema)
            System.err.println("Error al inicializar catálogo: " + e.getMessage());
        }
    }
    
    /**
     * Agrega un dispositivo a la lista
     * @param dispositivo Dispositivo a agregar
     */
    public void agregarDispositivo(DispositivoAgricola dispositivo) {
        if (dispositivo != null && validarDispositivoUnico(dispositivo.getId())) {
            dispositivos.add(dispositivo);
        }
    }
    
    /**
     * Valida que no exista otro dispositivo con el mismo ID
     * @param id ID a validar
     * @return true si es único, false si ya existe
     */
    private boolean validarDispositivoUnico(String id) {
        for (DispositivoAgricola d : dispositivos) {
            if (d.getId().equals(id)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Obtiene la lista completa de dispositivos
     * @return Lista polimórfica de dispositivos
     */
    public List<DispositivoAgricola> getListaDispositivos() {
        return dispositivos;
    }
    
    /**
     * Busca un dispositivo por ID
     * @param id ID del dispositivo
     * @return Dispositivo encontrado
     * @throws DispositivoNoEncontradoException Si no se encuentra
     */
    public DispositivoAgricola buscarPorId(String id) 
            throws DispositivoNoEncontradoException {
        return gestorBusqueda.buscarPorId(dispositivos, id);
    }
    
    /**
     * Busca dispositivos por nombre (búsqueda parcial)
     * @param nombre Nombre o parte del nombre
     * @return Lista de dispositivos que coinciden
     */
    public List<DispositivoAgricola> buscarPorNombre(String nombre) {
        return gestorBusqueda.buscarPorNombre(dispositivos, nombre);
    }
    
    /**
     * Ordena la lista por consumo eléctrico (menor a mayor)
     */
    public void ordenarPorConsumo() {
        gestorOrdenamiento.ordenarPorConsumo(dispositivos);
    }
    
    /**
     * Obtiene estadísticas del sistema
     * @return String con estadísticas formateadas
     */
    public String obtenerEstadisticas() {
        int totalDispositivos = dispositivos.size();
        int dispositivosMedibles = 0;
        int dispositivosAccionables = 0;
        int dispositivosRegistrables = 0;
        double consumoTotal = 0.0;
        
        for (DispositivoAgricola d : dispositivos) {
            consumoTotal += d.getConsumoElectrico();
            
            if (d instanceof Medible) dispositivosMedibles++;
            if (d instanceof Accionable) dispositivosAccionables++;
            if (d instanceof Registrable) dispositivosRegistrables++;
        }
        
        double consumoPromedio = totalDispositivos > 0 ? consumoTotal / totalDispositivos : 0.0;
        
        return String.format(
            "╔══════════════════════════════════════════════╗\n" +
            "║     ESTADÍSTICAS DEL SISTEMA                 ║\n" +
            "╠══════════════════════════════════════════════╣\n" +
            "║ Total dispositivos: %-24d ║\n" +
            "║ Dispositivos medibles: %-21d ║\n" +
            "║ Dispositivos accionables: %-18d ║\n" +
            "║ Dispositivos  registrables: %-17d ║\n" +
            "║ Consumo total: %-26.2f W ║\n" +
            "║ Consumo promedio: %-23.2f W ║\n" +
            "╚══════════════════════════════════════════════╝",
            totalDispositivos,
            dispositivosMedibles,
            dispositivosAccionables,
            dispositivosRegistrables,
            consumoTotal,
            consumoPromedio
        );
    }
}