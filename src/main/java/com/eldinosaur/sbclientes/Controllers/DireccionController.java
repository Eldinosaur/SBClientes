package com.eldinosaur.sbclientes.Controllers;


import com.eldinosaur.sbclientes.DTO.*;
import com.eldinosaur.sbclientes.Models.DireccionModel;
import com.eldinosaur.sbclientes.Services.DireccionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/direcciones")
public class DireccionController {

    DireccionService direccionService;

    public DireccionController(DireccionService direccionService) {
        this.direccionService = direccionService;
    }

    @GetMapping("/listardirecciones/{idCliente}")
    public List<DireccionModel> obtenerDirecciones(@PathVariable Integer idCliente) {
        return direccionService.obtenerDirecciones(idCliente);
    }

    @PostMapping("/agregardireccion/{idCliente}")
    public String crearDireccion(@PathVariable int idCliente,@RequestBody  DireccionDTO direccionDTO) {
        direccionService.registrarDireccion(idCliente,direccionDTO);
        return "Creado Exitosamente";
    }

}
