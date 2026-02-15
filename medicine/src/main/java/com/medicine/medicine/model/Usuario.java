package com.medicine.medicine.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "usuarios")
public class Usuario {
    @Id
    @JsonProperty("id")
    private String id;
    private String nome;
    private String email;
    private String senha;
    private String fotoUrl;
}