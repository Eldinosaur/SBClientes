package com.eldinosaur.sbclientes.Services.Implementacion;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Models.DireccionModel;
import com.eldinosaur.sbclientes.Repository.ClienteRepository;
import com.eldinosaur.sbclientes.Services.ClienteService;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImplementation implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    public List<ClienteResponseDTO> obtenerClientesMatriz(String termino) {
        return clienteRepository.findClientesConDireccionMatriz(termino);
    }

    @Override
    public String crearCliente(ClienteResponseDTO clienteDTO) {

        if(clienteRepository.existsByNumeroIdentificacion(clienteDTO.getNumeroIdentificacion())) {
            throw new RuntimeException("El cliente existe en el sistema");
        }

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
        ClienteModel cliente = clienteRepository.findById(clienteDTO.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        if (!cliente.getNumeroIdentificacion().equals(clienteDTO.getNumeroIdentificacion())
                && clienteRepository.existsByNumeroIdentificacion(clienteDTO.getNumeroIdentificacion())) {
            throw new RuntimeException("Numero de identificacion existente en el sistema");
        }
        
        cliente.setTipoIdentificacion(clienteDTO.getTipoIdentificacion());
        cliente.setNumeroIdentificacion(clienteDTO.getNumeroIdentificacion());
        cliente.setNombreCliente(clienteDTO.getNombreCliente());
        cliente.setApellidoCliente(clienteDTO.getApellidoCliente());
        cliente.setCorreoCliente(clienteDTO.getCorreoCliente());
        cliente.setCelularCliente(clienteDTO.getCelularCliente());

        clienteRepository.save(cliente);
        return "Succes";
    }

    @Override
    public String eliminarCliente(int ID) {
        if(clienteRepository.existsById(ID)){
            clienteRepository.deleteById(ID);
        }else {
            throw new RuntimeException("No se encontro el cliente");
        }
        return "Success";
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
