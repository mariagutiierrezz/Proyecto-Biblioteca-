public class Libro {
    private String titulo;
    private Autor autor;
    private boolean disponible = true;

    public Libro(String titulo, Autor autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() { return titulo; }
    public Autor getAutor() { return autor; }

    public String toString() {
        return titulo + " - " + autor.getNombre() + (disponible ? " (Disponible)" : " (No)");
    }
}
