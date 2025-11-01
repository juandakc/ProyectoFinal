package estructuradatos.proyectofinal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class ServicioCatalogoTest {
    private ServicioCatalogo servicio;
    private Cancion cancion1, cancion2, cancion3;

    @BeforeEach
    public void inicializar() {
        servicio = new ServicioCatalogo();
        cancion1 = new Cancion(1, "Amor", "ArtistaA", "Pop", 2020, 210);
        cancion2 = new Cancion(2, "Amore", "ArtistaB", "Pop", 2019, 200);
        cancion3 = new Cancion(3, "RockYou", "ArtistaC", "Rock", 2018, 230);
        
        servicio.agregarNuevaCancion(cancion1);
        servicio.agregarNuevaCancion(cancion2);
        servicio.agregarNuevaCancion(cancion3);
    }

    @Test
    public void probarBusquedaPorTexto() {
        List<Cancion> resultados = servicio.buscarCancionesPorTexto("Amor");
        assertTrue(resultados.contains(cancion1));
        assertTrue(resultados.contains(cancion2));
        assertFalse(resultados.contains(cancion3));
    }

    @Test
    public void probarBusquedaPorGenero() {
        List<Cancion> resultados = servicio.buscarCancionesPorGenero("Pop");
        assertEquals(2, resultados.size());
        assertTrue(resultados.contains(cancion1));
        assertTrue(resultados.contains(cancion2));
    }

    @Test
    public void probarConteoDeGeneros() {
        Map<String, Integer> conteo = servicio.obtenerConteoDeCancionesPorGenero();
        assertEquals(2, conteo.get("Pop"));
        assertEquals(1, conteo.get("Rock"));
    }
}
