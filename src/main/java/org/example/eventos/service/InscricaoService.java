package org.example.eventos.service;

import org.example.eventos.dto.InscricaoRequestDTO;
import org.example.eventos.dto.InscricaoResponseDTO;
import org.example.eventos.exception.RecursoNaoEncontradoException;
import org.example.eventos.model.Evento;
import org.example.eventos.model.Inscricao;
import org.example.eventos.repository.EventoRepository;
import org.example.eventos.repository.InscricaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InscricaoService {

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Autowired
    private EventoRepository eventoRepository;

    public List<InscricaoResponseDTO> listarTodas() {
        return inscricaoRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public InscricaoResponseDTO buscarPorId(Long idInscricao) {
        return inscricaoRepository.findById(idInscricao)
                .RecursoNaoEncontrado(() -> new RecursoNaoEncontradoException("Inscrição não encontrada"));
    }

    public InscricaoResponseDTO cadastrar(InscricaoRequestDTO dto) {
        Evento evento = eventoRepository.findById(dto.idEvento());
                //TODO: adicionar a exception

        Inscricao inscricao = new Inscricao();

        inscricao.setNomeParticipante(dto.nomeParticipante());
        inscricao.setEmailParticipante(dto.emailParticipante());
        inscricao.setStatus(dto.status());
        inscricao.setEvento(dto.evento());

        Inscricao salva = inscricaoRepository.save(inscricao);

        return converterParaResponse(salva);
    }

    public InscricaoResponseDTO atualizar(Long idInscricao, InscricaoRequestDTO dto) {
        Inscricao inscricao = inscricaoRepository.findById(idInscricao);
                //TODO: adicionar a exception

        Evento evento = eventoRepository.findByIdEvento(dto.idEvento());
                //TODO: adicionar a exception

        inscricao.setNomeParticipante(dto.nomeParticipante());
        inscricao.setEmailParticipante(dto.emailParticipante());
        inscricao.setStatus(dto.status());
        inscricao.setEvento(evento);

        Inscricao atualizada = inscricaoRepository.save(inscricao);

        return converterParaResponse(atualizada);
    }

    public void deletar(Long idInscricao) {
       inscricaoRepository.deleteById(idInscricao);
                    //TODO: adicionar a exception

        //TODO: chamar método de deletar do repository
    }

    public List<InscricaoResponseDTO> listarPorEvento(InscricaoRequestDTO dto) {
        return inscricaoRepository.findByEventoId(dto.idEvento())
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    private InscricaoResponseDTO converterParaResponse(InscricaoRequestDTO dto) {

        Evento evento = eventoRepository.findById(dto.idEvento());

        Inscricao inscricao = new Inscricao();

        return new InscricaoResponseDTO(

                inscricao.getNomeParticipante(dto.nomeParticipante());
        inscricao.getEmailParticipante(dto.emailParticipante());
        inscricao.getStatus(dto.status());
        inscricao.getEvento(evento);
)

        Inscricao salvo = new inscricaoRepository.save(inscricao);
        return (salvo);


    }
}
//TODO: fazer os gets de "inscricao" conforme o que deve aparecer no response
// TODO: adicionar a exception