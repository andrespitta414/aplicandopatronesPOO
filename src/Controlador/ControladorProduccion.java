package Controlador;

import Modelo.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ControladorProduccion {
    private List<RegistroProduccion> registros = new ArrayList<>();

    public void agregarRegistro(RegistroProduccion registro) {
        registros.add(registro);
    }

    public double produccionPorServicio(String nombreServicio) {
        return registros.stream()
                .filter(r -> r.getServicio().getNombre().equalsIgnoreCase(nombreServicio))
                .mapToDouble(RegistroProduccion::getTotal)
                .sum();
    }

    public double produccionPorFuncionario(String nombreFuncionario) {
        return registros.stream()
                .filter(r -> r.getFuncionario().getNombre().equalsIgnoreCase(nombreFuncionario))
                .mapToDouble(RegistroProduccion::getTotal)
                .sum();
    }

    public double produccionPorFecha(LocalDate inicio, LocalDate fin) {
        return registros.stream()
                .filter(r -> !r.getFecha().isBefore(inicio) && !r.getFecha().isAfter(fin))
                .mapToDouble(RegistroProduccion::getTotal)
                .sum();
    }

    public List<RegistroProduccion> getRegistros() {
        return registros;
    }
}
