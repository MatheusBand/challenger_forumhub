package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.RespostaEntity;

public record RespostaDTO(
        String resposta,
        String autor) {

    public RespostaDTO(RespostaEntity resposta) {

        this(resposta.getResposta(), resposta.getUsuario().getNome());
    }
}
