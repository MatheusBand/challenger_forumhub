package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.EstadoDoTopicoEnum;
import com.matheus.forumhub.ForumHub.domain.TopicosEntity;

public record RespostaEditaTopicoDTO(String titulo,
                                     String mensagem,
                                     EstadoDoTopicoEnum status) {

    public RespostaEditaTopicoDTO(TopicosEntity topico) {
        this(topico.getTitulo(),
                topico.getMensagem(),
                topico.getStatus());
    }
}
