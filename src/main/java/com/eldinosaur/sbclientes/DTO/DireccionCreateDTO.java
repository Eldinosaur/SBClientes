package com.eldinosaur.sbclientes.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class DireccionCreateDTO {
    private String provincia;
    private String ciudad;
    private String direccion;
    private boolean matriz;
}
