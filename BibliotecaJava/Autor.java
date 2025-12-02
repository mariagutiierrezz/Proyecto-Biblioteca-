public class Autor {
    private String id;
    private String nombre;
    private String pais;
    private int nacimiento;

    public Autor(String id, String nombre, String pais, int nacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.nacimiento = nacimiento;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPais() { return pais; }
    public int getNacimiento() { return nacimiento; }

    public String toString() {
        return nombre + " (" + id + ") - " + pais + " - " + nacimiento;
    }
}
