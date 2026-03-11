import java.util.ArrayList;

public class Flota {
    private String nombreZona;
    private ArrayList<Vehiculo> listaVehiculos;

    public Flota(String nombreZona) {
        this.nombreZona = nombreZona;
        this.listaVehiculos = new ArrayList<>();
    }

    //Añadir vehículos
    public void addVehiculo (Vehiculo vehiculo) {
        if (vehiculo != null) {
            listaVehiculos.add(vehiculo);
        }
    }

    //Listar vehículos
    public void listVehiculos() {
        if (listaVehiculos.isEmpty()) {
            System.out.println("La flota está vacía.");
        } else {
            System.out.println("Listado de Vehículos en Flota " + nombreZona + ":\n");
            for (Vehiculo v : listaVehiculos) {
                System.out.println(v.toString());
            }
        }
    }

    // Eliminar por matrícula
    public void removeVehiculo(String matricula) {
        boolean eliminado = listaVehiculos.removeIf(v -> v.getMatricula().equalsIgnoreCase(matricula));
        if (eliminado) {
            System.out.println("Vehículo " + matricula + " eliminado correctamente.");
        } else {
            System.out.println("No se encontró ningún vehículo con esa matrícula.");
        }
    }
}