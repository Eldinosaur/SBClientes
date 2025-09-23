package com.eldinosaur.sbclientes.DTO;


import lombok.*;

@Getter @Setter
@NoArgsConstructor
@Builder
public class ClienteResponseDTO {

    private int idCliente;
    private int tipoIdentificacion;
    private String numeroIdentificacion;
    private String nombreCliente;
    private String apellidoCliente;
    private String correoCliente;
    private String celularCliente;

    private String provincia;
    private String ciudad;
    private String direccion;

    // Constructor para usar con JPQL directamente
    public ClienteResponseDTO(int idCliente, int tipoIdentificacion, String numeroIdentificacion,
                              String nombreCliente, String apellidoCliente, String correoCliente,
                              String celularCliente, String provincia, String ciudad, String direccion) {
        this.idCliente = idCliente;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroIdentificacion = numeroIdentificacion;
        this.nombreCliente = nombreCliente;
        this.apellidoCliente = apellidoCliente;
        this.correoCliente = correoCliente;
        this.celularCliente = celularCliente;
        this.provincia = provincia;
        this.ciudad = ciudad;
        this.direccion = direccion;
    }

}
