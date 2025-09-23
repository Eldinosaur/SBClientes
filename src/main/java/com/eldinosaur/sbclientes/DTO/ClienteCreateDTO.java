package com.eldinosaur.sbclientes.DTO;

import lombok.Data;

@Data
public class ClienteCreateDTO {
    private int tipoIdentificacion;
    private String numeroIdentificacion;
    private String nombreCliente;
    private String apellidoCliente;
    private String correoCliente;
    private String celularCliente;

    private DireccionDTO direccionMatriz;
}
