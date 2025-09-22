package com.eldinosaur.sbclientes.Services;

import com.eldinosaur.sbclientes.Models.ClienteModel;

import java.util.List;

public interface ClienteService {
    public String crearCliente (ClienteModel cliente);
    public String editarCliente (ClienteModel cliente);
    public String eliminarCliente (int ID);
    public ClienteModel obtenerCliente (int ID);
    public List<ClienteModel> obtenerClientes();
}
