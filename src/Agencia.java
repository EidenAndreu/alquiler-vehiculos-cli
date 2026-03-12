public class Agencia {
    private String nombre;
    //Navegabilidad
    private Flota flota;

    //Constructor

    public Agencia(String nombre, Flota flota) {
        this.nombre = nombre;
        this.flota = flota;
    }

    //Getters & Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Flota getFlota() {
        return flota;
    }

    public void setFlota(Flota flota) {
        this.flota = flota;
    }

    @Override
    public String toString() {
        return "Agencia: " + nombre + "\n Gestionando flota:" + (flota != null ? "Asignada" : "Sin flota");
    }
}
