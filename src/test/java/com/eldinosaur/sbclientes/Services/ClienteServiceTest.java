package com.eldinosaur.sbclientes.Services;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import com.eldinosaur.sbclientes.Repository.ClienteRepository;
import com.eldinosaur.sbclientes.Services.Implementation.ClienteServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClienteServiceTest {

    @InjectMocks
    private ClienteServiceImplementation clienteService;

    @Mock
    private ClienteRepository clienteRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // pruebas para crear cliente

    @Test
    void testCrearCliente_Exitoso() {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setNumeroIdentificacion("1234567890");
        dto.setTipoIdentificacion(1);
        dto.setNombreCliente("Anahi");
        dto.setApellidoCliente("Naranjo");
        dto.setCorreoCliente("dino@test.com");
        dto.setCelularCliente("0999999999");
        dto.setProvincia("Tungurahua");
        dto.setCiudad("Ambato");
        dto.setDireccion("Av. Guaytambos");

        when(clienteRepository.existsByNumeroIdentificacion(dto.getNumeroIdentificacion())).thenReturn(false);
        when(clienteRepository.save(any(ClienteModel.class))).thenAnswer(i -> i.getArgument(0));

        String resultado = clienteService.crearCliente(dto);

        assertEquals("Success", resultado);
        verify(clienteRepository, times(1)).save(any(ClienteModel.class));
    }


    @Test
    void testCrearCliente_NumeroIdentificacionExistente() {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setNumeroIdentificacion("1234567890");

        when(clienteRepository.existsByNumeroIdentificacion(dto.getNumeroIdentificacion())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> clienteService.crearCliente(dto));
        assertEquals("El cliente existe en el sistema", exception.getMessage());
    }

    // pruebas para editar cliente
    @Test
    void testEditarCliente_Exitoso() {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setIdCliente(1);
        dto.setNumeroIdentificacion("1234567890");
        dto.setTipoIdentificacion(1);
        dto.setNombreCliente("Anahi");
        dto.setApellidoCliente("Naranjo");
        dto.setCorreoCliente("dino@test.com");
        dto.setCelularCliente("0999999999");

        ClienteModel clienteExistente = new ClienteModel();
        clienteExistente.setIdCliente(1);
        clienteExistente.setNumeroIdentificacion("1234567890");

        when(clienteRepository.findById(1)).thenReturn(Optional.of(clienteExistente));
        when(clienteRepository.existsByNumeroIdentificacion(dto.getNumeroIdentificacion())).thenReturn(false);
        when(clienteRepository.save(any(ClienteModel.class))).thenAnswer(i -> i.getArgument(0));

        String resultado = clienteService.editarCliente(dto);

        assertEquals("Success", resultado);
        verify(clienteRepository, times(1)).save(any(ClienteModel.class));
    }

    @Test
    void testEditarCliente_NoExiste() {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setIdCliente(1);

        when(clienteRepository.findById(1)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> clienteService.editarCliente(dto));
        assertEquals("Cliente no encontrado", exception.getMessage());
    }

    @Test
    void testEditarCliente_NumeroIdentificacionDuplicado() {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setIdCliente(1);
        dto.setNumeroIdentificacion("1234567890");

        ClienteModel clienteExistente = new ClienteModel();
        clienteExistente.setIdCliente(1);
        clienteExistente.setNumeroIdentificacion("0000000000");

        when(clienteRepository.findById(1)).thenReturn(Optional.of(clienteExistente));
        when(clienteRepository.existsByNumeroIdentificacion(dto.getNumeroIdentificacion())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> clienteService.editarCliente(dto));
        assertEquals("Numero de identificacion existente en el sistema", exception.getMessage());
    }

    // pruebas para eliminar cliente
    @Test
    void testEliminarCliente_Exitoso() {
        int idCliente = 1;
        when(clienteRepository.existsById(idCliente)).thenReturn(true);
        doNothing().when(clienteRepository).deleteById(idCliente);

        String resultado = clienteService.eliminarCliente(idCliente);

        assertEquals("Success", resultado);
        verify(clienteRepository, times(1)).deleteById(idCliente);
    }

    @Test
    void testEliminarCliente_NoExiste() {
        int idCliente = 1;
        when(clienteRepository.existsById(idCliente)).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> clienteService.eliminarCliente(idCliente));
        assertEquals("No se encontro el cliente", exception.getMessage());
    }

    // prueba para obtener clientes
    @Test
    void testObtenerClientesMatriz_ConResultados() {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setNombreCliente("Anahi");

        when(clienteRepository.findClientesConDireccionMatriz("Anahi")).thenReturn(List.of(dto));

        List<ClienteResponseDTO> result = clienteService.obtenerClientesMatriz("Anahi");

        assertEquals(1, result.size());
        assertEquals("Anahi", result.get(0).getNombreCliente());
    }

    @Test
    void testObtenerClientesMatriz_ListaVacia() {
        when(clienteRepository.findClientesConDireccionMatriz("Dino")).thenReturn(List.of());

        List<ClienteResponseDTO> result = clienteService.obtenerClientesMatriz("Dino");

        assertTrue(result.isEmpty());
    }
}
