package com.medicine.medicine.service;

import com.medicine.medicine.model.Medicamento;
import com.medicine.medicine.model.Usuario;
import com.medicine.medicine.repository.MedicamentoRepository;
import com.medicine.medicine.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class MedicamentoService {

    @Autowired
    private MedicamentoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Medicamento> listarTodos(){
        return repository.findAll();
    }

    public Medicamento salvar(Medicamento medicamento){
        if (!usuarioRepository.existsById(medicamento.getUsuarioId())) {
            throw new RuntimeException("Não posso salvar! Esse usuário não existe no sistema.");
        }
        return repository.save(medicamento);
    }

    public void deletar(String id){
        repository.deleteById(id);
    }

    public Medicamento atualizar(String id, Medicamento medicamentoNovo){
        return repository.findById(id).map(medicamentoExistente -> {
            medicamentoExistente.setNome(medicamentoNovo.getNome());
            medicamentoExistente.setDiasSemana(medicamentoNovo.getDiasSemana());
            medicamentoExistente.setConfiguracao(medicamentoNovo.getConfiguracao());
            medicamentoExistente.setEstoqueAtual(medicamentoNovo.getEstoqueAtual());
            medicamentoExistente.setDuracaoDias(medicamentoNovo.getDuracaoDias());
            return repository.save(medicamentoExistente);
        }).orElseThrow(() -> new RuntimeException("Medicamento não encontrado!" ));
    }

    public List<Medicamento> listarPorUsuario(String usuarioId){
        return repository.findByUsuarioId(usuarioId);
    }

}
