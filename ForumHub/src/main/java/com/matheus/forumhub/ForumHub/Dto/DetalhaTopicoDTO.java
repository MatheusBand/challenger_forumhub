package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.CursoEnum;
import com.matheus.forumhub.ForumHub.domain.EstadoDoTopicoEnum;
import com.matheus.forumhub.ForumHub.domain.TopicosEntity;

import java.time.LocalDateTime;
import java.util.List;

public record DetalhaTopicoDTO(String titulo,
                               String mensagem,
                               LocalDateTime dataCriacao,
                               EstadoDoTopicoEnum status,
                               String autor,
                               CursoEnum curso,

                               List<RespostaDTO> respostas) {

    public DetalhaTopicoDTO(TopicosEntity topico, String usuarioNome, List<RespostaDTO> respostas) {

        this(topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getStatus(),
                usuarioNome,
                topico.getCurso(),
                respostas);
    }
}
