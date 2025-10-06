package Modelo;

import java.time.LocalDate;

public class RegistroProduccion {
    private static int contador = 1;
    private int id;
    private LocalDate fecha;
    private Servicio servicio;
    private Funcionario funcionario;
    private Vehiculo vehiculo;
    private double total;

    public RegistroProduccion(LocalDate fecha, Servicio servicio, Funcionario funcionario, Vehiculo vehiculo) {
        this.id = contador++;
        this.fecha = fecha;
        this.servicio = servicio;
        this.funcionario = funcionario;
        this.vehiculo = vehiculo;
        this.total = calcularTotal();
    }

    public double calcularTotal() {
        return servicio.getCosto(vehiculo.getTipo());
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Registro #" + id + " | Fecha: " + fecha +
                " | Servicio: " + servicio.getNombre() +
                " | Funcionario: " + funcionario.getNombre() +
                " | Vehículo: " + vehiculo.getTipo() +
                " | Total: $" + total;
    }
}
