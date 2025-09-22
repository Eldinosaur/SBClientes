package com.eldinosaur.sbclientes.Services.Implementacion;

import com.eldinosaur.sbclientes.Repository.ClienteRepository;
import com.eldinosaur.sbclientes.Services.ClienteService;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImplementation implements ClienteService {

    ClienteRepository clienteRepository;

    public ClienteServiceImplementation(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public String crearCliente(ClienteModel cliente) {
        //Aqui va mas logica de negocio
        clienteRepository.save(cliente);
        return "Succes";
    }

    @Override
    public String editarCliente(ClienteModel cliente) {

        clienteRepository.save(cliente);
        return "Succes";
    }

    @Override
    public String eliminarCliente(int ID) {
        if(clienteRepository.existsById(ID)){
            clienteRepository.deleteById(ID);
        }
        return "Success";
    }

    @Override
    public ClienteModel obtenerCliente(int ID) {

        return clienteRepository.findById(ID).get();

    }

    @Override
    public List<ClienteModel> obtenerClientes() {

        return clienteRepository.findAll();

    }
}
