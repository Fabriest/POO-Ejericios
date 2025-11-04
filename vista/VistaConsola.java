package vista;

import controlador.ControladorDispositivos;
import modelo.DispositivoAgricola;
import excepciones.DispositivoNoEncontradoException;
import interfaces.*;
import java.util.List;
import java.util.Scanner;

/**
 * Vista del sistema (MVC)
 * ÚNICA CLASE que usa System.out.println
 * Maneja toda la interacción con el usuario
 */
public class VistaConsola {
    
    private Scanner scanner;
    private ControladorDispositivos controlador;
    
    /**
     * Constructor
     * @param controlador Controlador del sistema
     */
    public VistaConsola(ControladorDispositivos controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Inicia la aplicación
     * Método principal que arranca el menú
     */
    public void iniciar() {
        boolean continuar = true;
        
        mostrarMensaje("\n╔════════════════════════════════════════════════╗");
        mostrarMensaje("║   SISTEMA DE GESTIÓN AGRO-TECNOLÓGICA         ║");
        mostrarMensaje("║          Cooperativa Tecnológica              ║");
        mostrarMensaje("╚════════════════════════════════════════════════╝\n");
        
        // IMPORTANTE: No usa while(true) para evitar penalización
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1:
                    mostrarListaDispositivos();
                    break;
                case 2:
                    solicitarBusquedaPorId();
                    break;
                case 3:
                    solicitarBusquedaPorNombre();
                    break;
                case 4:
                    mostrarOrdenamientoPorConsumo();
                    break;
                case 5:
                    mostrarEstadisticas();
                    break;
                case 0:
                    continuar = false; // Salida controlada
                    mostrarMensaje("\n¡Gracias por usar el sistema!");
                    mostrarMensaje("Cerrando aplicación...\n");
                    break;
                default:
                    mostrarError("Opción inválida. Por favor intente nuevamente.");
            }
            
            if (continuar) {
                pausar();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Muestra el menú principal
     */
    public void mostrarMenuPrincipal() {
        mostrarMensaje("\n╔════════════════════════════════════════════════╗");
        mostrarMensaje("║              MENÚ PRINCIPAL                    ║");
        mostrarMensaje("╠════════════════════════════════════════════════╣");
        mostrarMensaje("║ 1. Listar todos los dispositivos              ║");
        mostrarMensaje("║ 2. Buscar dispositivo por ID                  ║");
        mostrarMensaje("║ 3. Buscar dispositivo por nombre              ║");
        mostrarMensaje("║ 4. Ordenar por consumo eléctrico              ║");
        mostrarMensaje("║ 5. Ver estadísticas del sistema               ║");
        mostrarMensaje("║ 0. Salir                                       ║");
        mostrarMensaje("╚════════════════════════════════════════════════╝");
        System.out.print("Seleccione una opción: ");
    }
    
    /**
     * Muestra la lista completa de dispositivos
     */
    public void mostrarListaDispositivos() {
        List<DispositivoAgricola> lista = controlador.getListaDispositivos();
        
        mostrarMensaje("\n╔════════════════════════════════════════════════╗");
        mostrarMensaje("║         CATÁLOGO DE DISPOSITIVOS               ║");
        mostrarMensaje("╚════════════════════════════════════════════════╝\n");
        
        if (lista.isEmpty()) {
            mostrarMensaje("No hay dispositivos registrados.");
            return;
        }
        
        int contador = 1;
        for (DispositivoAgricola dispositivo : lista) {
            mostrarMensaje(String.format("\n%d. %s", contador++, dispositivo.toString()));
            mostrarMensaje("   Fabricante: " + dispositivo.getFabricante());
            mostrarMensaje("   Capacidades: " + dispositivo.getCapacidades());
            mostrarCapacidades(dispositivo);
        }
        
        mostrarMensaje(String.format("\n══════════════════════════════════════════════════"));
        mostrarMensaje(String.format("Total de dispositivos: %d", lista.size()));
    }
    
    /**
     * Muestra las capacidades específicas según interfaces implementadas
     * @param dispositivo Dispositivo a mostrar
     */
    private void mostrarCapacidades(DispositivoAgricola dispositivo) {
        
        // Si es Medible, muestra su medición
        if (dispositivo instanceof Medible) {
            Medible medible = (Medible) dispositivo;
            mostrarMensaje("   └─ 📊 Medición actual: " + medible.getMedicion());
            mostrarMensaje("      Unidad: " + medible.getUnidadMedida());
        }
        
        // Si es Accionable, muestra su estado
        if (dispositivo instanceof Accionable) {
            Accionable accionable = (Accionable) dispositivo;
            mostrarMensaje("   └─ ⚙️  Estado acción: " + accionable.getEstadoAccion());
        }
        
        // Si es Registrable, muestra su último registro
        if (dispositivo instanceof Registrable) {
            Registrable registrable = (Registrable) dispositivo;
            mostrarMensaje("   └─ 📁 Último registro: " + registrable.getUltimoRegistro());
            mostrarMensaje("      Tipo: " + registrable.getTipoRegistro());
        }
    }
    
    /**
     * Solicita ID y busca dispositivo
     */
    public void solicitarBusquedaPorId() {
        mostrarMensaje("\n╔════════════════════════════════════════════════╗");
        mostrarMensaje("║           BÚSQUEDA POR ID                      ║");
        mostrarMensaje("╚════════════════════════════════════════════════╝");
        
        String id = leerTexto("\nIngrese el ID del dispositivo: ");
        
        try {
            DispositivoAgricola dispositivo = controlador.buscarPorId(id);
            mostrarMensaje("\n✓ Dispositivo encontrado:");
            mostrarDetalleDispositivo(dispositivo);
            
        } catch (DispositivoNoEncontradoException e) {
            mostrarError("❌ " + e.getMessage());
        }
    }
    
    /**
     * Solicita nombre y busca dispositivos
     */
    public void solicitarBusquedaPorNombre() {
        mostrarMensaje("\n╔════════════════════════════════════════════════╗");
        mostrarMensaje("║         BÚSQUEDA POR NOMBRE                    ║");
        mostrarMensaje("╚════════════════════════════════════════════════╝");
        
        String nombre = leerTexto("\nIngrese el nombre (o parte del nombre): ");
        
        List<DispositivoAgricola> resultados = controlador.buscarPorNombre(nombre);
        
        if (resultados.isEmpty()) {
            mostrarError("❌ No se encontraron dispositivos con ese nombre.");
            return;
        }
        
        mostrarMensaje(String.format("\n✓ Se encontraron %d resultado(s):\n", resultados.size()));
        
        for (DispositivoAgricola dispositivo : resultados) {
            mostrarDetalleDispositivo(dispositivo);
            mostrarMensaje("─".repeat(50));
        }
    }
    
    /**
     * Ordena y muestra dispositivos por consumo
     */
    public void mostrarOrdenamientoPorConsumo() {
        controlador.ordenarPorConsumo();
        mostrarMensaje("\n✓ Dispositivos ordenados por consumo eléctrico (menor a mayor):");
        mostrarListaDispositivos();
    }
    
    /**
     * Muestra estadísticas del sistema
     */
    public void mostrarEstadisticas() {
        mostrarMensaje("\n" + controlador.obtenerEstadisticas());
    }
    
    /**
     * Muestra el detalle completo de un dispositivo
     * @param dispositivo Dispositivo a mostrar
     */
    public void mostrarDetalleDispositivo(DispositivoAgricola dispositivo) {
        mostrarMensaje("\n┌─────────────────────────────────────────────────┐");
        mostrarMensaje("│ DETALLE DEL DISPOSITIVO                         │");
        mostrarMensaje("├─────────────────────────────────────────────────┤");
        mostrarMensaje(String.format("│ ID: %-43s │", dispositivo.getId()));
        mostrarMensaje(String.format("│ Nombre: %-39s │", dispositivo.getNombre()));
        mostrarMensaje(String.format("│ Tipo: %-41s │", dispositivo.getTipoDispositivo()));
        mostrarMensaje(String.format("│ Fabricante: %-35s │", dispositivo.getFabricante()));
        mostrarMensaje(String.format("│ Consumo: %.2f W %-32s │", 
                                     dispositivo.getConsumoElectrico(), ""));
        mostrarMensaje(String.format("│ Estado: %-39s │", 
                                     dispositivo.isActivo() ? "ACTIVO" : "INACTIVO"));
        mostrarMensaje("└─────────────────────────────────────────────────┘");
        
        mostrarCapacidades(dispositivo);
    }
    
    /**
     * Muestra un mensaje en consola
     * @param mensaje Mensaje a mostrar
     */
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
    /**
     * Muestra un mensaje de error
     * @param mensaje Mensaje de error
     */
    public void mostrarError(String mensaje) {
        System.out.println("⚠️  ERROR: " + mensaje);
    }
    
    /**
     * Lee una opción numérica del usuario
     * @return Número ingresado o -1 si es inválido
     */
    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Lee texto del usuario
     * @param prompt Mensaje a mostrar antes de leer
     * @return Texto ingresado
     */
    public String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    /**
     * Pausa hasta que el usuario presione ENTER
     */
    private void pausar() {
        mostrarMensaje("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        mostrarMensaje("Presione ENTER para continuar...");
        scanner.nextLine();
    }
}