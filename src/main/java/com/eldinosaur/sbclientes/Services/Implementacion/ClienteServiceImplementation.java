package com.eldinosaur.sbclientes.Services.Implementacion;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Models.DireccionModel;
import com.eldinosaur.sbclientes.Repository.ClienteRepository;
import com.eldinosaur.sbclientes.Services.ClienteService;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImplementation implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImplementation(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public String crearCliente(ClienteResponseDTO clienteDTO) {
        //Aqui va mas logica de negocio
        ClienteModel cliente = new ClienteModel();

        cliente.setTipoIdentificacion(clienteDTO.getTipoIdentificacion());
        cliente.setNumeroIdentificacion(clienteDTO.getNumeroIdentificacion());
        cliente.setNombreCliente(clienteDTO.getNombreCliente());
        cliente.setApellidoCliente(clienteDTO.getApellidoCliente());
        cliente.setCorreoCliente(clienteDTO.getCorreoCliente());
        cliente.setCelularCliente(clienteDTO.getCelularCliente());

        DireccionModel direccion = new DireccionModel();

        direccion.setProvincia(clienteDTO.getProvincia());
        direccion.setCiudad(clienteDTO.getCiudad());
        direccion.setDireccion(clienteDTO.getDireccion());
        direccion.setMatriz(true);
        direccion.setIdCliente(cliente);

        cliente.setDirecciones(List.of(direccion));

        clienteRepository.save(cliente);
        return "Succes";
    }

    @Override
    public String editarCliente(ClienteResponseDTO clienteDTO) {
        ClienteModel cliente = mapToEntity(clienteDTO);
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
    public ClienteResponseDTO obtenerCliente(int ID) {
        ClienteModel cliente = clienteRepository.findById(ID).get();
        return mapToDTO(cliente);

    }

    @Override
    public List<ClienteResponseDTO> obtenerClientes() {

        return clienteRepository.findAll().stream().map(this::mapToDTO).toList();

    }

    @Override
    public List<ClienteResponseDTO> obtenerClientesMatriz() {
        return clienteRepository.findClientesConDireccionMatriz();
    }


    private ClienteModel mapToEntity(ClienteResponseDTO clienteDTO) {
        ClienteModel cliente = new ClienteModel();
        cliente.setIdCliente(clienteDTO.getIdCliente());
        cliente.setTipoIdentificacion(clienteDTO.getTipoIdentificacion());
        cliente.setNumeroIdentificacion(clienteDTO.getNumeroIdentificacion());
        cliente.setNombreCliente(clienteDTO.getNombreCliente());
        cliente.setApellidoCliente(clienteDTO.getApellidoCliente());
        cliente.setCorreoCliente(clienteDTO.getCorreoCliente());
        cliente.setCelularCliente(clienteDTO.getCelularCliente());
        return cliente;
    }

    private ClienteResponseDTO mapToDTO(ClienteModel cliente) {
        ClienteResponseDTO clienteDTO = new ClienteResponseDTO();
        clienteDTO.setIdCliente(cliente.getIdCliente());
        clienteDTO.setTipoIdentificacion(cliente.getTipoIdentificacion());
        clienteDTO.setNumeroIdentificacion(cliente.getNumeroIdentificacion());
        clienteDTO.setNombreCliente(cliente.getNombreCliente());
        clienteDTO.setApellidoCliente(cliente.getApellidoCliente());
        clienteDTO.setCorreoCliente(cliente.getCorreoCliente());
        clienteDTO.setCelularCliente(cliente.getCelularCliente());
        return clienteDTO;
    }
}
