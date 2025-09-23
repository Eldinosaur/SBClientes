package com.eldinosaur.sbclientes.Models;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
// "\"Clientes\"" <- Eso hará que identifique cuando sea mayusculas, lo mismo para las columnas
@Table(name="clientes")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteModel {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int idCliente;
    @Column(name = "tipo_identificacion")
    private int tipoIdentificacion;
    @Column(name = "numero_identificacion")
    private String numeroIdentificacion;
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Column(name = "apellido_cliente")
    private String apellidoCliente;
    @Column(name = "correo_cliente")
    private String correoCliente;
    @Column(name = "celular_cliente")
    private String celularCliente;
    
    @OneToMany(mappedBy = "idCliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<DireccionModel> direcciones;

}
