package com.eldinosaur.sbclientes.Services;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Models.ClienteModel;

import java.util.List;

public interface ClienteService {
    public String crearCliente (ClienteResponseDTO cliente);
    public String editarCliente (ClienteResponseDTO cliente);
    public String eliminarCliente (int ID);
    public ClienteResponseDTO obtenerCliente (int ID);
    public List<ClienteResponseDTO> obtenerClientes();
    public List<ClienteResponseDTO> obtenerClientesMatriz();
}
