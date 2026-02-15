package com.medicine.medicine.repository;

import com.medicine.medicine.model.Medicamento;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface MedicamentoRepository extends MongoRepository<Medicamento, String> {
    List<Medicamento> findByUsuarioId(String usuarioId);
    void deleteByUsuarioId(String usuarioId);
}
