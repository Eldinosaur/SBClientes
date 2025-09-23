package com.eldinosaur.sbclientes.Repository;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

//Repository una interfaz para evitar escribir el codigo sql a mano en operaciones basicas
public interface ClienteRepository  extends JpaRepository<ClienteModel,Integer> {

    @Query("SELECT new com.eldinosaur.sbclientes.DTO.ClienteResponseDTO(" +
            "c.idCliente, c.tipoIdentificacion, c.numeroIdentificacion, c.nombreCliente, " +
            "c.apellidoCliente, c.correoCliente, c.celularCliente, " +
            "d.provincia, d.ciudad, d.direccion) " +
            "FROM ClienteModel c " +
            "JOIN c.direcciones d " +
            "WHERE d.matriz = true")
    List<ClienteResponseDTO> findClientesConDireccionMatriz();

}
