package com.eldinosaur.sbclientes.Controllers;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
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

    @GetMapping("/obtenerclientes/{termino}")
    public List<ClienteResponseDTO> obtenerClientes(@PathVariable String termino) {
        return clienteService.obtenerClientesMatriz(termino);

    }

    @PostMapping("/nuevocliente")
    public String crearCliente(@RequestBody ClienteResponseDTO cliente) {
        clienteService.crearCliente(cliente);
        return "Creado Exitoso";
    }

    @PutMapping("/editarcliente")
    public String editarCliente(@RequestBody ClienteResponseDTO cliente) {
        clienteService.editarCliente(cliente);
        return "Editado Exitoso";
    }

    @DeleteMapping("/eliminarcliente/{ID}")
    public String eliminarCliente(@PathVariable("ID") int ID) {
        clienteService.eliminarCliente(ID);
        return "Eliminado Exitoso";
    }

}
