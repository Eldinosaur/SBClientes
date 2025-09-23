package com.eldinosaur.sbclientes;

import com.eldinosaur.sbclientes.Controllers.DireccionController;
import com.eldinosaur.sbclientes.DTO.DireccionDTO;
import com.eldinosaur.sbclientes.Models.DireccionModel;
import com.eldinosaur.sbclientes.Services.DireccionService;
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

class DireccionControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private DireccionController direccionController;

    @Mock
    private DireccionService direccionService;

    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(direccionController)
                .setControllerAdvice(new ExceptionHandlerController()) // Para manejar excepciones globales
                .build();
    }

    // --- CASOS POSITIVOS ---

    @Test
    void testObtenerDirecciones() throws Exception {
        DireccionModel direccion = new DireccionModel();
        direccion.setCiudad("Ambato");
        when(direccionService.obtenerDirecciones(1)).thenReturn(List.of(direccion));

        mockMvc.perform(get("/direcciones/listardirecciones/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].ciudad").value("Ambato"));

        verify(direccionService, times(1)).obtenerDirecciones(1);
    }

    @Test
    void testCrearDireccion() throws Exception {
        DireccionDTO direccionDTO = new DireccionDTO();
        direccionDTO.setProvincia("Tungurahua");
        direccionDTO.setCiudad("Ambato");
        direccionDTO.setDireccion("Av. Quito 123");

        when(direccionService.registrarDireccion(eq(1), any(DireccionDTO.class))).thenReturn("Success");

        mockMvc.perform(post("/direcciones/agregardireccion/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(direccionDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("Creado Exitosamente"));

        verify(direccionService, times(1)).registrarDireccion(eq(1), any(DireccionDTO.class));
    }

    // --- CASOS NEGATIVOS ---

    @Test
    void testObtenerDireccionesVacia() throws Exception {
        when(direccionService.obtenerDirecciones(2)).thenReturn(List.of());

        mockMvc.perform(get("/direcciones/listardirecciones/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());

        verify(direccionService, times(1)).obtenerDirecciones(2);
    }

    @Test
    void testCrearDireccionClienteNoEncontrado() throws Exception {
        DireccionDTO direccionDTO = new DireccionDTO();
        direccionDTO.setProvincia("Tungurahua");
        direccionDTO.setCiudad("Ambato");
        direccionDTO.setDireccion("Av. Quito 123");

        // Simula excepción cuando no se encuentra el cliente
        when(direccionService.registrarDireccion(eq(99), any(DireccionDTO.class)))
                .thenThrow(new RuntimeException("Cliente no encontrado"));

        mockMvc.perform(post("/direcciones/agregardireccion/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(direccionDTO)))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Cliente no encontrado"));

        verify(direccionService, times(1)).registrarDireccion(eq(99), any(DireccionDTO.class));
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
