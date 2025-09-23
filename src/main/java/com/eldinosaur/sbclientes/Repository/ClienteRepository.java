package com.eldinosaur.sbclientes.Repository;

import com.eldinosaur.sbclientes.DTO.ClienteResponseDTO;
import com.eldinosaur.sbclientes.Models.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

//Repository una interfaz para evitar escribir el codigo sql a mano en operaciones basicas
public interface ClienteRepository  extends JpaRepository<ClienteModel,Integer> {

    @Query("SELECT new com.eldinosaur.sbclientes.DTO.ClienteResponseDTO(" +
            "c.idCliente, c.tipoIdentificacion, c.numeroIdentificacion, c.nombreCliente, " +
            "c.apellidoCliente, c.correoCliente, c.celularCliente, " +
            "d.provincia, d.ciudad, d.direccion) " +
            "FROM ClienteModel c " +
            "JOIN c.direcciones d " +
            "WHERE (LOWER(c.numeroIdentificacion) " +
            "LIKE LOWER(CONCAT('%', :termino, '%')) " +
            "or LOWER(c.nombreCliente)" +
            "LIKE LOWER(CONCAT('%', :termino, '%'))" +
            "or LOWER(c.apellidoCliente)" +
            "LIKE LOWER(CONCAT('%', :termino, '%')))" +
            "and d.matriz = true")
    List<ClienteResponseDTO> findClientesConDireccionMatriz(String termino);

    boolean existsByNumeroIdentificacion(String numeroIdentificacion);

    Optional<ClienteModel> findByNumeroIdentificacion(String numeroIdentificacion);

}
