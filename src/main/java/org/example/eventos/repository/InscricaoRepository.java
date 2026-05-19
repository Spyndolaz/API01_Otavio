package org.example.eventos.repository;

import org.example.eventos.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

  Inscricao findById(Long id);

  Inscricao findByEventoId(Long idEvento);
    //TODO: criar método para listar inscrições de um determinado evento.
}
