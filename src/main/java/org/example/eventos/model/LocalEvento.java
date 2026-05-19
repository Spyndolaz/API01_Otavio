package org.example.eventos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class LocalEvento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLocal;

    @NotBlank
    private String nome;

    @NotBlank
    private String endereco;

    @NotNull
    private Integer capacidade;

    @OneToMany(mappedBy = "Evento")
    public List<Evento> eventos = new ArrayList<>();

    public LocalEvento() {}
}
