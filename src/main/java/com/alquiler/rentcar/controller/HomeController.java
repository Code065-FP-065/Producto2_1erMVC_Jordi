package com.alquiler.rentcar.controller;

import com.alquiler.rentcar.model.Alquiler;
import com.alquiler.rentcar.model.Cliente;
import com.alquiler.rentcar.model.EstadoVehiculo;
import com.alquiler.rentcar.model.Vehiculo;
import com.alquiler.rentcar.repository.AlquilerRepository;
import com.alquiler.rentcar.repository.ClienteRepository;
import com.alquiler.rentcar.repository.VehiculoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    private final ClienteRepository clienteRepository;
    private final VehiculoRepository vehiculoRepository;
    private final AlquilerRepository alquilerRepository;

    public HomeController(ClienteRepository clienteRepository,
              VehiculoRepository vehiculoRepository,
              AlquilerRepository alquilerRepository) {
    this.clienteRepository = clienteRepository;
    this.vehiculoRepository = vehiculoRepository;
    this.alquilerRepository = alquilerRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
    long totalClientes = clienteRepository.count();
    long vehiculosDisponibles = vehiculoRepository.findAll().stream()
        .filter(v -> v.getEstado() == EstadoVehiculo.DISPONIBLE)
        .count();
    long alquileresActivos = alquilerRepository.findAll().stream()
        .filter(a -> "EN_CURSO".equalsIgnoreCase(a.getEstado()))
        .count();

    List<Cliente> ultimosClientes = clienteRepository.findAll().stream()
        .sorted(Comparator.comparingLong(Cliente::getId).reversed())
        .limit(3)
        .collect(Collectors.toList());

    List<Vehiculo> vehiculosDisponiblesLista = vehiculoRepository.findAll().stream()
        .filter(v -> v.getEstado() == EstadoVehiculo.DISPONIBLE)
        .limit(3)
        .collect(Collectors.toList());

    List<Alquiler> alquileresRecientes = alquilerRepository.findAll().stream()
        .sorted(Comparator.comparingLong(Alquiler::getId).reversed())
        .limit(3)
        .collect(Collectors.toList());

    model.addAttribute("totalClientes", totalClientes);
    model.addAttribute("vehiculosDisponibles", vehiculosDisponibles);
    model.addAttribute("alquileresActivos", alquileresActivos);
    model.addAttribute("ultimosClientes", ultimosClientes);
    model.addAttribute("vehiculosDisponiblesLista", vehiculosDisponiblesLista);
    model.addAttribute("alquileresRecientes", alquileresRecientes);
    return "home";
    }
}
