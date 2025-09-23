package com.eldinosaur.sbclientes;

import com.eldinosaur.sbclientes.Controllers.ClienteController;
import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Services.ClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ClienteControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private ClienteController clienteController;

    @Mock
    private ClienteService clienteService;

    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(clienteController)
                .setControllerAdvice(new ExceptionHandlerController()) // Añadido para manejo de excepciones
                .build();
    }

    @Test
    void testObtenerClientes() throws Exception {
        ClienteResponseDTO cliente = new ClienteResponseDTO();
        cliente.setNombreCliente("Anahi");
        when(clienteService.obtenerClientesMatriz("Anahi")).thenReturn(List.of(cliente));

        mockMvc.perform(get("/clientes/obtenerclientes/Anahi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombreCliente").value("Anahi"));

        verify(clienteService, times(1)).obtenerClientesMatriz("Anahi");
    }

    @Test
    void testObtenerClientesListaVacia() throws Exception {
        when(clienteService.obtenerClientesMatriz("Nada")).thenReturn(List.of());

        mockMvc.perform(get("/clientes/obtenerclientes/Nada"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        verify(clienteService, times(1)).obtenerClientesMatriz("Nada");
    }

    @Test
    void testCrearCliente() throws Exception {
        ClienteResponseDTO cliente = new ClienteResponseDTO();
        cliente.setNombreCliente("Anahi");

        when(clienteService.crearCliente(any(ClienteResponseDTO.class))).thenReturn("Success");

        mockMvc.perform(post("/clientes/nuevocliente")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isOk())
                .andExpect(content().string("Creado Exitoso"));

        verify(clienteService, times(1)).crearCliente(any(ClienteResponseDTO.class));
    }

    @Test
    void testCrearClienteExcepcion() throws Exception {
        ClienteResponseDTO cliente = new ClienteResponseDTO();
        cliente.setNombreCliente("Anahi");

        when(clienteService.crearCliente(any(ClienteResponseDTO.class)))
                .thenThrow(new RuntimeException("Cliente ya existe"));

        mockMvc.perform(post("/clientes/nuevocliente")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Cliente ya existe"));

        verify(clienteService, times(1)).crearCliente(any(ClienteResponseDTO.class));
    }

    @Test
    void testEditarCliente() throws Exception {
        ClienteResponseDTO cliente = new ClienteResponseDTO();
        cliente.setNombreCliente("Dino");

        when(clienteService.editarCliente(any(ClienteResponseDTO.class))).thenReturn("Success");

        mockMvc.perform(put("/clientes/editarcliente")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isOk())
                .andExpect(content().string("Editado Exitoso"));

        verify(clienteService, times(1)).editarCliente(any(ClienteResponseDTO.class));
    }

    @Test
    void testEditarClienteExcepcion() throws Exception {
        ClienteResponseDTO cliente = new ClienteResponseDTO();
        cliente.setNombreCliente("Dino");

        when(clienteService.editarCliente(any(ClienteResponseDTO.class)))
                .thenThrow(new RuntimeException("Cliente no encontrado"));

        mockMvc.perform(put("/clientes/editarcliente")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Cliente no encontrado"));

        verify(clienteService, times(1)).editarCliente(any(ClienteResponseDTO.class));
    }

    @Test
    void testEliminarCliente() throws Exception {
        int idCliente = 1;
        when(clienteService.eliminarCliente(idCliente)).thenReturn("Success");

        mockMvc.perform(delete("/clientes/eliminarcliente/{ID}", idCliente))
                .andExpect(status().isOk())
                .andExpect(content().string("Eliminado Exitoso"));

        verify(clienteService, times(1)).eliminarCliente(idCliente);
    }

    @Test
    void testEliminarClienteExcepcion() throws Exception {
        int idCliente = 1;
        when(clienteService.eliminarCliente(idCliente))
                .thenThrow(new RuntimeException("No se encontró el cliente"));

        mockMvc.perform(delete("/clientes/eliminarcliente/{ID}", idCliente))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("No se encontró el cliente"));

        verify(clienteService, times(1)).eliminarCliente(idCliente);
    }
    @ControllerAdvice
    public class ExceptionHandlerController {

        @ExceptionHandler(RuntimeException.class)
        public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
            // Retorna el mensaje de la excepción con un status 500 (Internal Server Error)
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
        }
    }
}
