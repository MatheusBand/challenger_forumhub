package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.RespostaEntity;

public record UsuarioSimplesDTO(String nomeUsuario) {

    public UsuarioSimplesDTO(RespostaEntity usuarioResposta){

        this(usuarioResposta.getUsuario().getNome());
    }
}
