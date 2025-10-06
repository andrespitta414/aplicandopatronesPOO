package Vista;

import Modelo.*;
import Controlador.*;
import java.time.LocalDate;
import java.util.*;

public class VistaProduccion {
    private Scanner sc = new Scanner(System.in);
    private ControladorProduccion controlador = new ControladorProduccion();

    private List<Servicio> servicios = Arrays.asList(
            new Servicio("Lavado Básico",
                    "Incluye lavado exterior, lavado interior y aspirada.",
                    15000, 20000),

            new Servicio("Lavado Especial",
                    "Incluye lavado básico más polichado con máquina y ceras de alta calidad.",
                    25000, 30000),

            new Servicio("Desinfección Básica",
                    "Desinfección con máquina generadora de ozono.",
                    18000, 22000),

            new Servicio("Desinfección Avanzada",
                    "Desinfección básica + limpieza interior con máquina de vapor.",
                    25000, 30000),

            new Servicio("Combo 1",
                    "Lavado, polichado y desengrasante por debajo.",
                    35000, 40000),

            new Servicio("Combo 2",
                    "Combo 1 + grafitado de chasis.",
                    40000, 45000),

            new Servicio("Combo 3",
                    "Combo 2 + desinfección avanzada completa.",
                    50000, 55000)
    );

    private List<Funcionario> funcionarios = Arrays.asList(
            new Funcionario("Carlos"),
            new Funcionario("Laura"),
            new Funcionario("Andrés")
    );

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n=== CENTRO DE LAVADO 'LA ESTRELLA' ===");
            System.out.println("1. Registrar servicio realizado");
            System.out.println("2. Consultar producción por servicio");
            System.out.println("3. Consultar producción por funcionario");
            System.out.println("4. Consultar producción por rango de fechas");
            System.out.println("5. Mostrar registros");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarServicio();
                case 2 -> consultarPorServicio();
                case 3 -> consultarPorFuncionario();
                case 4 -> consultarPorFechas();
                case 5 -> mostrarRegistros();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void registrarServicio() {
        System.out.println("\n--- Registrar Servicio ---");
        System.out.println("Seleccione un servicio:");
        for (int i = 0; i < servicios.size(); i++)
            System.out.println((i + 1) + ". " + servicios.get(i));

        int sIndex = sc.nextInt() - 1;
        Servicio servicio = servicios.get(sIndex);

        System.out.println("Seleccione un funcionario:");
        for (int i = 0; i < funcionarios.size(); i++)
            System.out.println((i + 1) + ". " + funcionarios.get(i));

        int fIndex = sc.nextInt() - 1;
        Funcionario funcionario = funcionarios.get(fIndex);

        sc.nextLine();
        System.out.print("Tipo de vehículo (Automovil/Camioneta): ");
        String tipo = sc.nextLine();
        Vehiculo vehiculo = new Vehiculo(tipo);

        LocalDate fecha = LocalDate.now();
        RegistroProduccion registro = new RegistroProduccion(fecha, servicio, funcionario, vehiculo);
        controlador.agregarRegistro(registro);

        mostrarResultados("Registro exitoso: " + registro);
    }

    private void consultarPorServicio() {
        System.out.print("Ingrese el nombre del servicio: ");
        String nombre = sc.nextLine();
        double total = controlador.produccionPorServicio(nombre);
        mostrarResultados("Producción total del servicio '" + nombre + "': $" + total);
    }

    private void consultarPorFuncionario() {
        System.out.print("Ingrese el nombre del funcionario: ");
        String nombre = sc.nextLine();
        double total = controlador.produccionPorFuncionario(nombre);
        mostrarResultados("Producción total de '" + nombre + "': $" + total);
    }

    private void consultarPorFechas() {
        System.out.print("Ingrese fecha inicial (YYYY-MM-DD): ");
        LocalDate inicio = LocalDate.parse(sc.nextLine());
        System.out.print("Ingrese fecha final (YYYY-MM-DD): ");
        LocalDate fin = LocalDate.parse(sc.nextLine());
        double total = controlador.produccionPorFecha(inicio, fin);
        mostrarResultados("Producción total entre " + inicio + " y " + fin + ": $" + total);
    }

    private void mostrarRegistros() {
        controlador.getRegistros().forEach(System.out::println);
    }

    public void mostrarResultados(String mensaje) {
        System.out.println("\n>>> " + mensaje);
    }

    public static void main(String[] args) {
        new VistaProduccion().mostrarMenu();
    }
}
