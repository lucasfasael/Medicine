package com.medicine.medicine.service;

import com.medicine.medicine.model.Usuario;
import com.medicine.medicine.repository.MedicamentoRepository;
import com.medicine.medicine.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    MedicamentoRepository medicamentoRepository;

    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    public Usuario salvar(Usuario usuario) {
        return repository.save(usuario);
    }

    public void deletar(String id) {
        medicamentoRepository.deleteByUsuarioId(id);
        repository.deleteById(id);
    }

    public Usuario atualizar(String id, Usuario usuarioNovosDados){
        return repository.findById(id).map(usuarioExistente -> {
            usuarioExistente.setNome(usuarioNovosDados.getNome());
            usuarioExistente.setEmail(usuarioNovosDados.getEmail());
            usuarioExistente.setSenha(usuarioNovosDados.getSenha());
            usuarioExistente.setFotoUrl(usuarioNovosDados.getFotoUrl());
            return repository.save(usuarioExistente);
        }).orElseThrow(() -> new RuntimeException("Usuário não encontrado com o id: " + id));

    }

}