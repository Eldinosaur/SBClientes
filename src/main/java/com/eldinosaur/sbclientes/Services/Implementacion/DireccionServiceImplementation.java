package com.eldinosaur.sbclientes.Services.Implementacion;


import com.eldinosaur.sbclientes.DTO.DireccionDTO;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import com.eldinosaur.sbclientes.Models.DireccionModel;
import com.eldinosaur.sbclientes.Repository.ClienteRepository;
import com.eldinosaur.sbclientes.Repository.DireccionRepository;
import com.eldinosaur.sbclientes.Services.DireccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DireccionServiceImplementation implements DireccionService {

    private final ClienteRepository clienteRepository;
    private final DireccionRepository direccionRepository;

    @Override
    public String registrarDireccion(int idCliente, DireccionDTO direccionDTO) {

        ClienteModel cliente = clienteRepository.findById(idCliente).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        DireccionModel direccion= new DireccionModel();
        direccion.setIdCliente(cliente);
        direccion.setProvincia(direccionDTO.getProvincia());
        direccion.setCiudad(direccionDTO.getCiudad());
        direccion.setDireccion(direccionDTO.getDireccion());
        direccion.setMatriz(false);
        direccionRepository.save(direccion);
        return "Success";
    }

    @Override
    public List<DireccionModel> obtenerDirecciones(int idCliente) {
        return direccionRepository.findByIdCliente_IdCliente(idCliente);
    }
}
