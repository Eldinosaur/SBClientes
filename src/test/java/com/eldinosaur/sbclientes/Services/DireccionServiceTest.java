package com.eldinosaur.sbclientes.Services;

import com.eldinosaur.sbclientes.DTO.DireccionDTO;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import com.eldinosaur.sbclientes.Models.DireccionModel;
import com.eldinosaur.sbclientes.Repository.ClienteRepository;
import com.eldinosaur.sbclientes.Repository.DireccionRepository;
import com.eldinosaur.sbclientes.Services.Implementation.DireccionServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DireccionServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private DireccionRepository direccionRepository;

    @InjectMocks
    private DireccionServiceImplementation direccionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Inicializa los mocks antes de cada test
    }

    // pruebas registro de direccion
    @Test
    void registrarDireccion_CuandoClienteExiste_DevuelveSuccess() {
        // Arrange: Cliente y DTO de dirección
        int idCliente = 1;
        DireccionDTO dto = new DireccionDTO();
        dto.setProvincia("Tungurahua");
        dto.setCiudad("Ambato");
        dto.setDireccion("Av. Guaytambos");

        ClienteModel cliente = new ClienteModel();
        cliente.setIdCliente(idCliente);

        when(clienteRepository.findById(idCliente)).thenReturn(Optional.of(cliente));

        // Act: Registramos la dirección
        String resultado = direccionService.registrarDireccion(idCliente, dto);

        // Assert: Validamos que se guardó correctamente
        assertEquals("Success", resultado);
        verify(direccionRepository, times(1)).save(any(DireccionModel.class));
    }

    void registrarDireccion_CuandoClienteNoExiste_LanzaException() {
        int idCliente = 99;
        DireccionDTO dto = new DireccionDTO();

        when(clienteRepository.findById(idCliente)).thenReturn(Optional.empty());

        // Validamos que lance excepción y no guarde la dirección
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> direccionService.registrarDireccion(idCliente, dto));

        assertEquals("Cliente no encontrado", exception.getMessage());
        verify(direccionRepository, never()).save(any(DireccionModel.class));
    }

    // pruebas obtener direcciones

    @Test
    void obtenerDirecciones_DevuelveListaDeDirecciones() {
        int idCliente = 1;

        DireccionModel dir1 = new DireccionModel();
        dir1.setIdDireccion(1);
        dir1.setCiudad("Ambato");
        dir1.setProvincia("Tungurahua");
        dir1.setDireccion("Av. Guaytambos");

        DireccionModel dir2 = new DireccionModel();
        dir2.setIdDireccion(2);
        dir2.setCiudad("Baños");
        dir2.setProvincia("Tungurahua");
        dir2.setDireccion("Calle Central");

        when(direccionRepository.findByIdCliente_IdCliente(idCliente)).thenReturn(List.of(dir1, dir2));

        // Act: Obtenemos la lista de direcciones
        List<DireccionModel> resultado = direccionService.obtenerDirecciones(idCliente);

        // Assert: Verificamos que se obtuvieron todas
        assertEquals(2, resultado.size());
        assertEquals("Ambato", resultado.get(0).getCiudad());
        assertEquals("Baños", resultado.get(1).getCiudad());
        verify(direccionRepository, times(1)).findByIdCliente_IdCliente(idCliente);
    }


    @Test
    void obtenerDirecciones_ListaVacia() {
        int idCliente = 1;

        when(direccionRepository.findByIdCliente_IdCliente(idCliente)).thenReturn(List.of());

        List<DireccionModel> resultado = direccionService.obtenerDirecciones(idCliente);

        assertTrue(resultado.isEmpty());
        verify(direccionRepository, times(1)).findByIdCliente_IdCliente(idCliente);
    }
}
