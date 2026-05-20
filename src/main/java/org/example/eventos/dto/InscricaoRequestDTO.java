package org.example.eventos.dto;

import org.example.eventos.model.Evento;

public record InscricaoRequestDTO(

        String nomeParticipante,
        String emailParticipante,
        String status,
        Evento evento,
        Long idEvento

) {
}
