package com.eldinosaur.sbclientes.Repository;

import com.eldinosaur.sbclientes.Models.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;

//Repository una interfaz para evitar escribir el codigo sql a mano en operaciones basicas
public interface ClienteRepository  extends JpaRepository<ClienteModel,Integer> {
}
