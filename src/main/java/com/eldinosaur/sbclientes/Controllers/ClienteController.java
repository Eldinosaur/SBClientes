package com.eldinosaur.sbclientes.Controllers;

import com.eldinosaur.sbclientes.Models.ClienteModel;
import com.eldinosaur.sbclientes.Services.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/clientes")
@RestController
public class ClienteController {

    ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/obtenercliente/{ID}")
    public ClienteModel obtenerCliente(@PathVariable("ID") int ID) {
        return clienteService.obtenerCliente(ID);

    }

    @GetMapping("/obtenerclientes")
    public List<ClienteModel> obtenerClientes() {
        return clienteService.obtenerClientes();

    }

    @PostMapping("/nuevocliente")
    public String crearCliente(@RequestBody ClienteModel cliente) {
        clienteService.crearCliente(cliente);
        return "Creado Exitoso";
    }

    @PutMapping("/editarcliente")
    public String editarCliente(@RequestBody ClienteModel cliente) {
        clienteService.editarCliente(cliente);
        return "Editado Exitoso";
    }

    @DeleteMapping("/eliminarcliente/{ID}")
    public String eliminarCliente(@PathVariable("ID") int ID) {
        clienteService.eliminarCliente(ID);
        return "Eliminado Exitoso";
    }

}
