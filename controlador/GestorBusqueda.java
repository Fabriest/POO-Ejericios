package controlador;

import excepciones.DispositivoNoEncontradoException;
import java.util.ArrayList;
import java.util.List;
import modelo.DispositivoAgricola;

/**
 * Clase especializada en búsquedas de dispositivos
 * Sigue el principio de Responsabilidad Única
 */
public class GestorBusqueda {
    
    /**
     * Busca un dispositivo por ID exacto
     * @param lista Lista de dispositivos
     * @param id ID a buscar
     * @return Dispositivo encontrado
     * @throws DispositivoNoEncontradoException Si no se encuentra
     */
    public DispositivoAgricola buscarPorId(List<DispositivoAgricola> lista, String id) 
            throws DispositivoNoEncontradoException {
        
        // Validación defensiva
        if (id == null || id.trim().isEmpty()) {
            throw new DispositivoNoEncontradoException("El ID no puede estar vacío");
        }
        
        // Búsqueda
        for (DispositivoAgricola dispositivo : lista) {
            if (dispositivo.getId().equalsIgnoreCase(id.trim())) {
                return dispositivo;
            }
        }
        
        // No encontrado
        throw new DispositivoNoEncontradoException("No se encontró dispositivo con ID: " + id);
    }
    
    /**
     * Busca dispositivos por nombre (búsqueda parcial)
     * @param lista Lista de dispositivos
     * @param nombre Nombre o parte del nombre a buscar
     * @return Lista de dispositivos que coinciden
     */
    public List<DispositivoAgricola> buscarPorNombre(List<DispositivoAgricola> lista, 
                                                      String nombre) {
        List<DispositivoAgricola> resultados = new ArrayList<>();
        
        if (nombre == null || nombre.trim().isEmpty()) {
            return resultados;
        }
        
        String nombreBuscado = nombre.toLowerCase().trim();
        
        for (DispositivoAgricola dispositivo : lista) {
            String nombreDispositivo = dispositivo.getNombre().toLowerCase();
            
            if (nombreDispositivo.contains(nombreBuscado)) {
                resultados.add(dispositivo);
            }
        }
        
        return resultados;
    }
}