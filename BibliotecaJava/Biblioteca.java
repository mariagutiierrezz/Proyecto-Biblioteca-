import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Autor> autores = new ArrayList<>();
    private ArrayList<Libro> libros = new ArrayList<>();

    public void agregarAutor(Autor a) { autores.add(a); }
    public void agregarLibro(Libro l) { libros.add(l); }

    public ArrayList<Autor> getAutores() { return autores; }
    public ArrayList<Libro> getLibros() { return libros; }

    public Autor buscarAutorPorNombre(String nombre) {
        for (Autor a : autores) {
            if (a.getNombre().equalsIgnoreCase(nombre)) return a;
        }
        return null;
    }

    public Libro buscarLibroPorTitulo(String titulo) {
        for (Libro l : libros) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) return l;
        }
        return null;
    }
}
