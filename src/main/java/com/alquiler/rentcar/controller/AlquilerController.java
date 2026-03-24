package com.alquiler.rentcar.controller;

import com.alquiler.rentcar.model.Alquiler;
import com.alquiler.rentcar.repository.AlquilerRepository;
import com.alquiler.rentcar.repository.ClienteRepository;
import com.alquiler.rentcar.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alquileres")
public class AlquilerController {

    @Autowired
    private AlquilerRepository alquilerRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private VehiculoRepository vehiculoRepository;

    // 1. Listar alquileres
    @GetMapping
    public String listarAlquileres(Model model) {
        model.addAttribute("listaAlquileres", alquilerRepository.findAll());
        return "alquileres";
    }

    // 2. Mostrar formulario para crear un nuevo alquiler
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoAlquiler(Model model) {
        Alquiler alquiler = new Alquiler();
        model.addAttribute("alquiler", alquiler);
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("vehiculos", vehiculoRepository.findAll());
        return "nuevo_alquiler";
    }

    // 3. Guardar un nuevo alquiler
    @PostMapping
    public String guardarAlquiler(@ModelAttribute("alquiler") Alquiler alquiler) {
        alquilerRepository.save(alquiler);
        return "redirect:/alquileres";
    }

    // 4. Mostrar formulario para editar un alquiler
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarAlquiler(@PathVariable Long id, Model model) {
        Alquiler alquiler = alquilerRepository.findById(id).orElse(null);
        if (alquiler == null) {
            return "redirect:/alquileres";
        }
        model.addAttribute("alquiler", alquiler);
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("vehiculos", vehiculoRepository.findAll());
        return "nuevo_alquiler";
    }

    // 5. Actualizar un alquiler
    @PostMapping("/{id}")
    public String actualizarAlquiler(@PathVariable Long id, @ModelAttribute("alquiler") Alquiler alquilerActualizado) {
        Alquiler alquiler = alquilerRepository.findById(id).orElse(null);
        if (alquiler == null) {
            return "redirect:/alquileres";
        }
        alquiler.setFechaInicio(alquilerActualizado.getFechaInicio());
        alquiler.setFechaFin(alquilerActualizado.getFechaFin());
        alquiler.setEstado(alquilerActualizado.getEstado());
        alquiler.setDias(alquilerActualizado.getDias());
        alquiler.setPrecioDiaAplicado(alquilerActualizado.getPrecioDiaAplicado());
        alquiler.setPrecioTotal(alquilerActualizado.getPrecioTotal());
        alquiler.setCliente(alquilerActualizado.getCliente());
        alquiler.setVehiculo(alquilerActualizado.getVehiculo());
        alquilerRepository.save(alquiler);
        return "redirect:/alquileres";
    }

    // 6. Eliminar un alquiler
    @GetMapping("/eliminar/{id}")
    public String eliminarAlquiler(@PathVariable Long id) {
        alquilerRepository.deleteById(id);
        return "redirect:/alquileres";
    }
}