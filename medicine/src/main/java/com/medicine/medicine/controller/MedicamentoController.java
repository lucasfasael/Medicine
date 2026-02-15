package com.medicine.medicine.controller;

import com.medicine.medicine.model.Medicamento;
import com.medicine.medicine.model.Usuario;
import com.medicine.medicine.service.MedicamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    @Autowired
    private MedicamentoService service;

    @GetMapping
    public List<Medicamento> listar(){
        return service.listarTodos();
    }

    @PostMapping
    public Medicamento cadastrar(@RequestBody Medicamento medicamento) {
        return service.salvar(medicamento);
    }

    @DeleteMapping
    public void deletar(String id){
        service.deletar(id);
    }

    @PutMapping("/{id}")
    public Medicamento atualizar(@PathVariable String id, @RequestBody Medicamento medicamento) {

        return service.atualizar(id, medicamento);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Medicamento> listarPorUsuario(@PathVariable String usuarioId){
        return service.listarPorUsuario(usuarioId);
    }

}
