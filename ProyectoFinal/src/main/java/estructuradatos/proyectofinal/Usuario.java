package estructuradatos.proyectofinal;

import java.util.LinkedList;
import java.util.Objects;

public class Usuario {
	private final String username;
	private String password;
	private String nombre;
	private final LinkedList<Cancion> listaFavoritos = new LinkedList<>();

	public Usuario(String username, String password, String nombre) {
		this.username = username;
		this.password = password;
		this.nombre = nombre;
	}

	public String getUsername() { return username; }
	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }

	public LinkedList<Cancion> getListaFavoritos() { return listaFavoritos; }
	public void addFavorito(Cancion c) { if (c != null && !listaFavoritos.contains(c)) listaFavoritos.add(c); }
	public void removeFavorito(Cancion c) { listaFavoritos.remove(c); }

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Usuario)) return false;
		Usuario usuario = (Usuario) o;
		return username.equals(usuario.username);
	}

	@Override
	public int hashCode() { return Objects.hash(username); }

	@Override
	public String toString() {
		return "Usuario{" + "username='" + username + '\'' + ", nombre='" + nombre + '\'' + '}';
	}
}