package org.example.eventos.repository;

import org.example.eventos.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

  List<Inscricao> findById(Long idInscricao);

  List<Inscricao> findByEventoId(Long idEvento);

  Inscricao deleteById(Long idInscricao);
    //TODO: criar método para listar inscrições de um determinado evento.
}
