package com.eldinosaur.sbclientes.Services.Implementacion;

import com.eldinosaur.sbclientes.DTO.DireccionDTO;
import com.eldinosaur.sbclientes.DTO.DireccionResponseDTO;
import com.eldinosaur.sbclientes.Repository.DireccionRepository;
import com.eldinosaur.sbclientes.Services.DireccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DireccionServiceImplementation implements DireccionService {

    private final DireccionRepository direccionRepository;

    @Override
    public String registrarDireccion(DireccionDTO direccionDTO) {
        return "";
    }

    @Override
    public List<DireccionResponseDTO> obtenerDirecciones(int clienteID) {
        return List.of();
    }
}
