package com.eldinosaur.sbclientes.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "direcciones")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DireccionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDireccion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private ClienteModel idCliente;
    @Column(name = "provincia")
    private String provincia;
    @Column(name = "ciudad")
    private String ciudad;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "matriz",  nullable = false)
    private boolean matriz;

}
