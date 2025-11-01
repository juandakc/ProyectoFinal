package estructuradatos.proyectofinal;

public class Cancion {

    private final int idCancion;
    private final String tituloCancion;
    private final String nombreArtista;
    private final String generoMusical;
    private final int añoLanzamiento;
    private final int duracionSegundos;

    public Cancion(int idCancion, String tituloCancion, String nombreArtista,
            String generoMusical, int añoLanzamiento, int duracionSegundos) {
        this.idCancion = idCancion;
        this.tituloCancion = tituloCancion;
        this.nombreArtista = nombreArtista;
        this.generoMusical = generoMusical;
        this.añoLanzamiento = añoLanzamiento;
        this.duracionSegundos = duracionSegundos;
    }

    public int getId() {
        return idCancion;
    }

    public String getTitulo() {
        return tituloCancion;
    }

    public String getArtista() {
        return nombreArtista;
    }

    public String getGenero() {
        return generoMusical;
    }

    public int getAnio() {
        return añoLanzamiento;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    @Override
    public String toString() {
        return String.format("Cancion: %s - Artista: %s (Genero: %s, Año: %d)",
                tituloCancion, nombreArtista, generoMusical, añoLanzamiento);
    }
}
