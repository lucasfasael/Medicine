package com.medicine.medicine.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "medicamentos")

public class Medicamento {
    @Id
    private String id;
    private String nome;
    private String usuarioId;

    // Novo: Lista de dias (Ex: ["Seg", "Ter", "Qua"])
    private List<String> diasSemana;

    // Novo: Lista de objetos com hora e dose
    private List<ConfigHorario> configuracao;

    // Opcional: Para controle de estoque que sugeri
    private Integer estoqueAtual;
    private Integer duracaoDias; // Nulo = Indeterminado

}
