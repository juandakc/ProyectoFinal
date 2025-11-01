package estructuradatos.proyectofinal;

import java.util.*;

public class GrafoSocial {
    private final Map<Usuario, Set<Usuario>> amigosDe = new HashMap<>();

    public void agregarUsuario(Usuario usuario) {
        if (!amigosDe.containsKey(usuario)) {
            amigosDe.put(usuario, new HashSet<>());
        }
    }

    public void agregarAmistad(Usuario usuario1, Usuario usuario2) {
        agregarUsuario(usuario1);
        agregarUsuario(usuario2);
        amigosDe.get(usuario1).add(usuario2);
        amigosDe.get(usuario2).add(usuario1);
    }

    public void eliminarAmistad(Usuario usuario1, Usuario usuario2) {
        Set<Usuario> amigos1 = amigosDe.get(usuario1);
        Set<Usuario> amigos2 = amigosDe.get(usuario2);
        if (amigos1 != null) amigos1.remove(usuario2);
        if (amigos2 != null) amigos2.remove(usuario1);
    }

    public Set<Usuario> buscarAmigosHastaNivel(Usuario usuarioInicial, int nivelMaximo) {
        Set<Usuario> resultado = new HashSet<>();
        Queue<Usuario> cola = new LinkedList<>();
        Map<Usuario, Integer> niveles = new HashMap<>();
        cola.add(usuarioInicial);
        niveles.put(usuarioInicial, 0);

        while (!cola.isEmpty()) {
            Usuario actual = cola.remove();
            int nivelActual = niveles.get(actual);
            if (nivelActual > 0) resultado.add(actual);
            if (nivelActual == nivelMaximo) continue;
            for (Usuario amigo : amigosDe.getOrDefault(actual, Collections.emptySet())) {
                if (!niveles.containsKey(amigo)) {
                    niveles.put(amigo, nivelActual + 1);
                    cola.add(amigo);
                }
            }
        }
        return resultado;
    }
}