
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class AA2_AlquilerVehiculos {

    Scanner teclado = new Scanner(System.in);
    Flota miFlota = new Flota("Barcelona");

    public static void main(String[] args) {
        AA2_AlquilerVehiculos prg = new AA2_AlquilerVehiculos();
        prg.inicio();
    }

    void inicio() {

        //Creación de la empresa madre, añadido de la flota a la empresa, creación de agencia y asignación de la flota
        VehiculosRent miEmpresa = new VehiculosRent("B12345678", "eRenting");
        miEmpresa.addFlota(miFlota);

        Agencia miAgencia = new Agencia("Sede Catalunya", miFlota);
        miEmpresa.addAgencia(miAgencia);

        System.out.println("Empresa: " + miEmpresa.getNombre() + "\n");
        System.out.println("Gestionando: " + miAgencia.getNombre());

        boolean salir = false;
        String opcio;
        do {
            System.out.println("");
            System.out.println("1. Añadir vehiculos en una flota");
            System.out.println("2. Mostrar vehiculos de una flota");
            System.out.println("3. Quitar un vehiculo de una flota");
            System.out.println("4. Ejemplo solución AA1");
            System.out.println("0. Salir de la aplicación");
            opcio = demanarOpcioMenu();
            switch (opcio) {
                case "1":
                    addVehiculoFlota();
                    break;
                case "2":
                    mostrarVehiculosFlota();
                    break;
                case "3":
                    quitarVehiculosFlota();
                    break;
                case "4":
                    ejemploAA1();
                    break;
                case "0":
                    salir = true;
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("¡Error! '" + opcio + "' no es una opción válida. Vuelve a intentarlo: ");
                    break;
            }
        } while (!salir);
    }

    String demanarOpcioMenu() {
        String resp;
        System.out.print("Elige una opción (1,2,3,4 o 0): ");
        resp = teclado.nextLine().trim();
        if (resp.isEmpty()) {
            return "No has escrito nada";
        }
        return resp;
    }

    void addVehiculoFlota() {

        int tipo = leerEnteroRango("\n¿Qué tipo de vehículo quieres añadir?\n1. Coche\n2. Moto\n3. Camión\n: ", 1, 3);

        System.out.print("Matricula: ");
        String matricula = teclado.nextLine();
        System.out.print("Marca: ");
        String marca = teclado.nextLine();
        System.out.print("Modelo: ");
        String modelo = teclado.nextLine();

        switch (tipo) {
            case 1:
                int puertas = leerEntero("Número de puertas: ");
                int plazas = leerEntero("Número de plazas: ");
                miFlota.addVehiculo(new Coche(matricula, marca, modelo, puertas, plazas));
                System.out.println("¡Coche añadido con éxito!");
                break;
            case 2:
                int cc = leerEntero("Cilindrada (cc): ");
                miFlota.addVehiculo(new Moto(matricula, marca, modelo, cc));
                System.out.println("¡Moto añadida con éxito!");
                break;
            case 3:
                int kg = leerEntero("Carga máxima (Kg): ");
                miFlota.addVehiculo(new Camion(matricula, marca, modelo, kg));
                System.out.println("¡Camión añadido con éxito!");
                break;
        }
    }

    void mostrarVehiculosFlota() {
        miFlota.listVehiculos();
    }

    void quitarVehiculosFlota() {
        System.out.println("Introduce la matrícula del vehículo que quieres eliminar: ");
        String matricula = teclado.nextLine();
        miFlota.removeVehiculo(matricula);
    }

    int leerEntero(String mensaje) {
        int numero = 0;
        boolean esValido = false;

        while (!esValido) {
            try {
                System.out.print(mensaje);
                String entrada = teclado.nextLine();
                numero = Integer.parseInt(entrada);
                esValido = true;
            } catch (NumberFormatException e) {
                System.out.println("¡Error! Por favor, introduce un número entero válido (solo dígitos).");
            }
        }
        return numero;
    }

    int leerEnteroRango(String mensaje, int min, int max) {
        int numero;
        do {
            numero = leerEntero(mensaje);
            if (numero < min || numero > max) {
                System.out.println("¡Error! La opción debe estar entre " + min + " y " + max + ".");
            }
        } while (numero < min || numero > max);
        return numero;
    }

    void ejemploAA1() {
//indicamos el formato de fecha a la que vamos a convertir nuestros tipos String
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        //1. Crea un objeto de cada una de las clases Coche, Moto y Camión
        Coche coche1 = new Coche("1122ABC", "Audi", "TT", 2, 4);
        Moto moto1 = new Moto("2233LML", "Piaggio", "Liberty", 125);
        Camion camion1 = new Camion("3344HJK", "Renault", "Jumpy", 560);

        //2. Crea dos objetos de tipo Cliente
        Cliente cliente1 = new Cliente("11222333A", "Ana");
        Cliente cliente2 = new Cliente("22333444B", "Josep");

        //3. Crea tres contratos de alquiler, uno para cada tipo de vehículo, dos de los contratos tendrán el mismo cliente
        ContratoAlquiler contrato1 = new ContratoAlquiler(LocalDate.parse("15/11/2022", formatter), LocalDate.parse("25/11/2022", formatter), 100, coche1, cliente1);
        ContratoAlquiler contrato2 = new ContratoAlquiler(LocalDate.parse("30/03/2022", formatter), LocalDate.parse("04/04/2022", formatter), 60, moto1, cliente2);
        ContratoAlquiler contrato3 = new ContratoAlquiler(LocalDate.parse("16/07/2022", formatter), LocalDate.parse("05/08/2022", formatter), 250, camion1, cliente1);

        //4. Utilizando los métodos toString, muestra por pantalla los datos de todos los objetos que has creado
        System.out.println("\nVEHÍCULOS: \n" + coche1.toString() + "\n" + moto1.toString() + "\n" + camion1.toString());
        System.out.println("\n///////////////////////////////////////////////////  \n");

        System.out.println("CLIENTES: \n" + cliente1 + "\n" + cliente2 + "\n");
        System.out.println("\n///////////////////////////////////////////////////  \n");

        System.out.println("\nCONTRATOS DE ALQUILER: \n" + "\nContrato 1" + contrato1
                + "\nContrato 2" + contrato2
                + "\nContrato 3" + contrato3);
    }

}
