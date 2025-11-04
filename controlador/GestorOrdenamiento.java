package controlador;

import modelo.DispositivoAgricola;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

/**
 * Clase especializada en ordenamiento de dispositivos
 * Sigue el principio de Responsabilidad Única
 */
public class GestorOrdenamiento {
    
    /**
     * Ordena la lista por consumo eléctrico (menor a mayor)
     * Usa el compareTo() implementado en DispositivoAgricola
     * @param lista Lista a ordenar
     */
    public void ordenarPorConsumo(List<DispositivoAgricola> lista) {
        Collections.sort(lista);
    }
    
    /**
     * Ordena la lista por nombre alfabéticamente
     * @param lista Lista a ordenar
     */
    public void ordenarPorNombre(List<DispositivoAgricola> lista) {
        Collections.sort(lista, new Comparator<DispositivoAgricola>() {
            @Override
            public int compare(DispositivoAgricola d1, DispositivoAgricola d2) {
                return d1.getNombre().compareToIgnoreCase(d2.getNombre());
            }
        });
    }
    
    /**
     * Ordena la lista por ID
     * @param lista Lista a ordenar
     */
    public void ordenarPorId(List<DispositivoAgricola> lista) {
        Collections.sort(lista, new Comparator<DispositivoAgricola>() {
            @Override
            public int compare(DispositivoAgricola d1, DispositivoAgricola d2) {
                return d1.getId().compareToIgnoreCase(d2.getId());
            }
        });
    }
}