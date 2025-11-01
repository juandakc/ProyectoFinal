package estructuradatos.proyectofinal;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ServicioUsuario {

    private final Map<String, Usuario> usuarios = new ConcurrentHashMap<>();
    private final GrafoSocial grafoSocial = new GrafoSocial();

    public boolean registrar(String username, String password, String nombre) {
        if (usuarios.containsKey(username)) {
            return false;
        }
        Usuario u = new Usuario(username, password, nombre);
        usuarios.put(username, u);
        grafoSocial.agregarUsuario(u);
        return true;
    }

    public Optional<Usuario> login(String username, String password) {
        Usuario u = usuarios.get(username);
        if (u != null && u.getPassword().equals(password)) {
            return Optional.of(u);
        }
        return Optional.empty();
    }

    public Optional<Usuario> obtener(String username) {
        return Optional.ofNullable(usuarios.get(username));
    }

    public boolean eliminarUsuario(String username) {
        Usuario u = usuarios.remove(username);
        return u != null;
    }

    public boolean seguir(String fromUser, String toUser) {
        Usuario a = usuarios.get(fromUser);
        Usuario b = usuarios.get(toUser);
        if (a == null || b == null) {
            return false;
        }
        grafoSocial.agregarAmistad(a, b);
        return true;
    }

    public boolean dejarDeSeguir(String fromUser, String toUser) {
        Usuario a = usuarios.get(fromUser);
        Usuario b = usuarios.get(toUser);
        if (a == null || b == null) {
            return false;
        }
        grafoSocial.eliminarAmistad(a, b);
        return true;
    }

    public List<Usuario> sugerirUsuarios(String username, int max) {
        Usuario u = usuarios.get(username);
        if (u == null) {
            return Collections.emptyList();
        }
        Set<Usuario> candidatos = grafoSocial.buscarAmigosHastaNivel(u, 2);
        candidatos.remove(u);
        return candidatos.stream().limit(max).collect(Collectors.toList());
    }

    public Map<String, Usuario> getUsuariosMap() {
        return usuarios;
    }

    public GrafoSocial getGrafoSocial() {
        return grafoSocial;
    }

    public boolean editarPerfil(String username, String nuevoNombre, String nuevaContrasena) {
        Usuario usuario = usuarios.get(username);
        if (usuario == null) {
            return false;
        }
        if (nuevoNombre != null && !nuevoNombre.isEmpty()) {
            usuario.setNombre(nuevoNombre);
        }
        if (nuevaContrasena != null && !nuevaContrasena.isEmpty()) {
            usuario.setPassword(nuevaContrasena);
        }
        return true;
    }

    public boolean agregarFavorito(String username, Cancion cancion) {
        Usuario usuario = usuarios.get(username);
        if (usuario == null || cancion == null) {
            return false;
        }
        usuario.addFavorito(cancion);
        return true;
    }

    public boolean eliminarFavorito(String username, Cancion cancion) {
        Usuario usuario = usuarios.get(username);
        if (usuario == null || cancion == null) {
            return false;
        }
        usuario.removeFavorito(cancion);
        return true;
    }

    public List<Cancion> obtenerFavoritos(String username) {
        Usuario usuario = usuarios.get(username);
        if (usuario == null) {
            return Collections.emptyList();
        }
        return new ArrayList<>(usuario.getListaFavoritos());
    }

    public String exportarFavoritosCSV(String username) {
        Usuario usuario = usuarios.get(username);
        if (usuario == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ID,Titulo,Artista,Genero,Año,Duracion\n");
        for (Cancion c : usuario.getListaFavoritos()) {
            sb.append(c.getId()).append(",")
                    .append(c.getTitulo()).append(",")
                    .append(c.getArtista()).append(",")
                    .append(c.getGenero()).append(",")
                    .append(c.getAnio()).append(",")
                    .append(c.getDuracionSegundos()).append("\n");
        }
        return sb.toString();
    }
}
