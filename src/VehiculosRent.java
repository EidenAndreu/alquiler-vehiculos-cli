import java.util.ArrayList;

public class VehiculosRent {
    private String nif;
    private String nombre;

    private ArrayList<Agencia> listaAgencias;
    private ArrayList<Flota> listaFlotas;
    private ArrayList<Cliente> listaClientes;

    public VehiculosRent(String nif, String nombre){
        this.nif=nif;
        this.nombre=nombre;
        this.listaAgencias= new ArrayList<>();
        this.listaFlotas= new ArrayList<>();
        this.listaClientes= new ArrayList<>();
    }

    //Getters & Setters Atributos simples


    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getters Arrays


    public ArrayList<Agencia> getListaAgencias() {
        return listaAgencias;
    }

    public ArrayList<Flota> getListaFlotas() {
        return listaFlotas;
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    //Métodos para añadir elementos a la empresa
    public void addAgencia(Agencia agencia) {
        listaAgencias.add(agencia);
    }

    public void addFlota(Flota flota) {
        listaFlotas.add(flota);
    }

    public void addCliente(Cliente cliente) {
        listaClientes.add(cliente);
    }
}
