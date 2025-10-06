package Modelo;

public class Servicio {
    private String nombre;
    private String descripcion;
    private double costoAutomovil;
    private double costoCamioneta;

    public Servicio(String nombre, String descripcion, double costoAutomovil, double costoCamioneta) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.costoAutomovil = costoAutomovil;
        this.costoCamioneta = costoCamioneta;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getCosto(String tipoVehiculo) {
        if (tipoVehiculo.equalsIgnoreCase("Automovil")) {
            return costoAutomovil;
        } else if (tipoVehiculo.equalsIgnoreCase("Camioneta")) {
            return costoCamioneta;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return nombre + " - " + descripcion +
                " (Automóvil: $" + costoAutomovil + ", Camioneta: $" + costoCamioneta + ")";
    }
}
