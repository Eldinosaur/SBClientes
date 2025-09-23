package com.eldinosaur.sbclientes.Repository;

import com.eldinosaur.sbclientes.Models.DireccionModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DireccionRepository extends JpaRepository<DireccionModel, Integer> {

    List<DireccionModel> findByIdCliente_IdCliente(int idCliente);
}
