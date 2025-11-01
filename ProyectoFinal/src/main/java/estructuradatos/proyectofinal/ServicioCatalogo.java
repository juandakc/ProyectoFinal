package estructuradatos.proyectofinal;

import java.util.*;

public class ServicioCatalogo {
    private final Map<Integer, Cancion> catalogoPorId = new HashMap<>();
    private final TreeMap<String, Cancion> catalogoPorTitulo = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public void agregarNuevaCancion(Cancion nuevaCancion) {
        catalogoPorId.put(nuevaCancion.getId(), nuevaCancion);
        catalogoPorTitulo.put(nuevaCancion.getTitulo(), nuevaCancion);
    }

    public Cancion encontrarCancionPorId(int idCancion) {
        return catalogoPorId.get(idCancion);
    }

    public Cancion encontrarCancionPorTituloExacto(String tituloCancion) {
        return catalogoPorTitulo.get(tituloCancion);
    }

    public List<Cancion> buscarCancionesPorTexto(String textoBusqueda) {
        List<Cancion> cancionesEncontradas = new ArrayList<>();
        for (Cancion cancion : catalogoPorTitulo.values()) {
            if (cancion.getTitulo().toLowerCase().contains(textoBusqueda.toLowerCase())) {
                cancionesEncontradas.add(cancion);
            }
        }
        return cancionesEncontradas;
    }

    public List<Cancion> obtenerTodasLasCanciones() {
        return new ArrayList<>(catalogoPorTitulo.values());
    }

    public List<Cancion> buscarCancionesPorGenero(String generoMusical) {
        List<Cancion> cancionesDelGenero = new ArrayList<>();
        for (Cancion cancion : catalogoPorId.values()) {
            if (cancion.getGenero().equalsIgnoreCase(generoMusical)) {
                cancionesDelGenero.add(cancion);
            }
        }
        return cancionesDelGenero;
    }

    public void eliminarCancionPorId(int idCancion) {
        Cancion cancionAEliminar = catalogoPorId.remove(idCancion);
        if (cancionAEliminar != null) {
            catalogoPorTitulo.remove(cancionAEliminar.getTitulo());
        }
    }

    public Map<String, Integer> obtenerConteoDeCancionesPorGenero() {
        Map<String, Integer> conteoGeneros = new HashMap<>();
        for (Cancion cancion : catalogoPorId.values()) {
            conteoGeneros.merge(cancion.getGenero(), 1, Integer::sum);
        }
        return conteoGeneros;
    }
}