package com.eldinosaur.sbclientes.Services;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Models.ClienteModel;

import java.util.List;

public interface ClienteService {
    public List<ClienteResponseDTO> obtenerClientesMatriz(String termino);
    public String crearCliente (ClienteResponseDTO cliente);
    public String editarCliente (ClienteResponseDTO cliente);
    public String eliminarCliente (int ID);
    }
