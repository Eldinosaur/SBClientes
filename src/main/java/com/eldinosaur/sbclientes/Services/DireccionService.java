package com.eldinosaur.sbclientes.Services;

import com.eldinosaur.sbclientes.DTO.DireccionDTO;
import com.eldinosaur.sbclientes.DTO.DireccionResponseDTO;

import java.util.List;

public interface DireccionService {
    public String registrarDireccion (int idCliente, DireccionDTO direccionDTO);
    public List<DireccionResponseDTO> obtenerDirecciones (int clienteID);
}
