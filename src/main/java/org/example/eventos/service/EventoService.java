package org.example.eventos.service;

import org.example.eventos.dto.EventoRequestDTO;
import org.example.eventos.dto.EventoResponseDTO;
import org.example.eventos.dto.InscricaoRequestDTO;
import org.example.eventos.dto.InscricaoResponseDTO;
import org.example.eventos.exception.RecursoNaoEncontradoException;
import org.example.eventos.model.Evento;
import org.example.eventos.model.Inscricao;
import org.example.eventos.repository.EventoRepository;
import org.example.eventos.repository.InscricaoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class EventoService {

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Autowired
    private EventoRepository eventoRepository;

    public List<InscricaoResponseDTO> listarTodas() {
        return eventoRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public InscricaoResponseDTO buscarPorId(Long idEvento) {
        return eventoRepository.findById(idEvento)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Inscrição não encontrada"));
    }

    public EventoResponseDTO cadastrar(EventoRequestDTO dto) {
        Evento evento = eventoRepository.findById(dto.id());
        //TODO: adicionar a exception

        Inscricao inscricao = new Inscricao();

        evento.setIdEvento(evento.getIdEvento());
        evento.setNome(dto.nome());
        evento.setDescricao(dto.descricao());
        evento.setDataEvento(dto.dataEvento());
        evento.setValorIngresso(dto.valorIngresso());

        evento = eventoRepository.save(evento);

        return (evento);
    }

    public EventoResponseDTO atualizar(EventoRequestDTO dto) {
        Evento evento = eventoRepository.findById(dto.idEvento);

        evento.setIdEvento(evento.getIdEvento());
        evento.setNome(dto.nome());
        evento.setDescricao(dto.descricao());
        evento.setDataEvento(dto.dataEvento());
        evento.setValorIngresso(dto.valorIngresso());

        evento = eventoRepository.save(evento);


        return converterParaResponse(evento);
    }

    public void deletar(Long idEvento) {
        eventoRepository.deleteById(idEvento);
    }
    public List<EventoResponseDTO> listarPorEvento(InscricaoRequestDTO dto) {
        return eventoRepository.findByIdEvento(dto.idEvento())
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }




}


