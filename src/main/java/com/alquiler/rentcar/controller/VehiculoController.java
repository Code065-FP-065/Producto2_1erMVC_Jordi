package com.alquiler.rentcar.controller;

import com.alquiler.rentcar.model.Vehiculo;
import com.alquiler.rentcar.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class VehiculoController {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    // 1. Mostrar la lista de vehículos disponibles
@GetMapping("/vehiculos")
public String listarVehiculos(Model model) {
    model.addAttribute("listaVehiculos", vehiculoRepository.findAll());
    return "vehiculos";
}

    // 2. Mostrar el formulario para crear un coche nuevo
    @GetMapping("/vehiculos/nuevo")
    public String mostrarFormulario(Model model) {
        Vehiculo vehiculo = new Vehiculo();
        model.addAttribute("vehiculo", vehiculo);
        return "nuevo_vehiculo";
    }

    // 3. Recibir los datos del formulario y guardarlos en la base de datos
    @PostMapping("/vehiculos")
    public String guardarVehiculo(@ModelAttribute("vehiculo") Vehiculo vehiculo) {
        vehiculoRepository.save(vehiculo);
        return "redirect:/vehiculos";
    }

    // 4. Eliminar un vehículo
    @GetMapping("/vehiculos/eliminar/{id}")
    public String eliminarVehiculo(@PathVariable Long id) {
        vehiculoRepository.deleteById(id);
        return "redirect:/vehiculos";
    }

    // 5. Mostrar formulario de edición de vehículo
    @GetMapping("/vehiculos/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Vehiculo vehiculo = vehiculoRepository.findById(id).orElse(null);
        if (vehiculo == null) {
            return "redirect:/vehiculos";
        }
        model.addAttribute("vehiculo", vehiculo);
        return "nuevo_vehiculo";
    }

    // 6. Guardar los cambios del vehículo editado
    @PostMapping("/vehiculos/{id}")
    public String actualizarVehiculo(@PathVariable Long id, @ModelAttribute("vehiculo") Vehiculo vehiculoActualizado) {
        Vehiculo vehiculo = vehiculoRepository.findById(id).orElse(null);
        if (vehiculo == null) {
            return "redirect:/vehiculos";
        }
        vehiculo.setMarca(vehiculoActualizado.getMarca());
        vehiculo.setModelo(vehiculoActualizado.getModelo());
        vehiculo.setMatricula(vehiculoActualizado.getMatricula());
        vehiculo.setEstado(vehiculoActualizado.getEstado());
        vehiculoRepository.save(vehiculo);
        return "redirect:/vehiculos";
    }
}