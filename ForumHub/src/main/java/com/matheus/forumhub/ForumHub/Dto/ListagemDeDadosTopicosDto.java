package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.EstadoDoTopicoEnum;
import com.matheus.forumhub.ForumHub.domain.TopicosEntity;

import java.time.LocalDateTime;

public record ListagemDeDadosTopicosDto(Long id,
                                        String titulo,
                                        String mensagem,
                                        LocalDateTime dataCriacao,
                                        EstadoDoTopicoEnum status,
                                        UsuarioSimplesDTO autor
){
    public ListagemDeDadosTopicosDto(TopicosEntity topico){

        this(topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getStatus(),
                new UsuarioSimplesDTO(String.valueOf(
                        topico.getUsuario()
                                .getNome())));
    }
}
