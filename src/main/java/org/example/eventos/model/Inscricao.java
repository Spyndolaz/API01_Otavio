package org.example.eventos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
public class Inscricao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInscricao;

    private String nomeParticipante;

    //pode-se usar o @Email para validar no DTO!
    @Email
    @NotBlank
    private String emailParticipante;

    @NotBlank
    private String status;

    //TODO: transformar em entidade e colocar relacionamento

    @ManyToOne
    @JoinColumn(name = "idInscricao")
    private Evento evento;

}
