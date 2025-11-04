package main;

import controlador.ControladorDispositivos;
import vista.VistaConsola;

/**
 * Clase principal del sistema
 * Punto de entrada de la aplicación
 * Implementa el patrón MVC
 * Fabricio Estrada 25230
 */
public class Main {
    
    /**
     * Método main - Inicia la aplicación
     * @param args Argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        
        // Crear el Controlador (gestiona modelo y lógica)
        ControladorDispositivos controlador = new ControladorDispositivos();
        
        // Crear la Vista (gestiona interfaz de usuario)
        VistaConsola vista = new VistaConsola(controlador);
        
        // Iniciar la aplicación
        vista.iniciar();
    }
}