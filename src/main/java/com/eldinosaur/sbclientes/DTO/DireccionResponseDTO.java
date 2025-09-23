package com.eldinosaur.sbclientes.DTO;

import lombok.*;

@Getter @Setter
@Builder
public class DireccionResponseDTO {
    private int idDireccion;
    private String provincia;
    private String ciudad;
    private String direccion;
}
