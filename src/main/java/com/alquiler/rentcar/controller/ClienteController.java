package com.alquiler.rentcar.controller;

import com.alquiler.rentcar.model.Cliente;
import com.alquiler.rentcar.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    // 1. Listar clientes
    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("listaClientes", clienteRepository.findAll());
        return "clientes";
    }

    // 2. Mostrar formulario para crear un nuevo cliente
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoCliente(Model model) {
        Cliente cliente = new Cliente();
        model.addAttribute("cliente", cliente);
        return "nuevo_cliente";
    }

    // 3. Guardar un nuevo cliente
    @PostMapping
    public String guardarCliente(@ModelAttribute("cliente") Cliente cliente) {
        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }

    // 4. Mostrar formulario para editar un cliente
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarCliente(@PathVariable Long id, Model model) {
        Cliente cliente = clienteRepository.findById(id).orElse(null);
        if (cliente == null) {
            return "redirect:/clientes";
        }
        model.addAttribute("cliente", cliente);
        return "nuevo_cliente";
    }

    // 5. Actualizar un cliente
    @PostMapping("/{id}")
    public String actualizarCliente(@PathVariable Long id, @ModelAttribute("cliente") Cliente clienteActualizado) {
        Cliente cliente = clienteRepository.findById(id).orElse(null);
        if (cliente == null) {
            return "redirect:/clientes";
        }
        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setApellidos(clienteActualizado.getApellidos());
        cliente.setEmail(clienteActualizado.getEmail());
        cliente.setTelefono(clienteActualizado.getTelefono());
        cliente.setDni(clienteActualizado.getDni());
        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }

    // 6. Eliminar un cliente
    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        clienteRepository.deleteById(id);
        return "redirect:/clientes";
    }
}