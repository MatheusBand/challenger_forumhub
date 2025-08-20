package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.RespostaEntity;

import java.time.LocalDateTime;

public record DetalhesRespostaDTO(
        Long id,
        LocalDateTime dataCriacao,
        String usuario,
        String topico,
        String resposta,
        UsuarioSimplesDTO usuarioRespondeu) {

    public DetalhesRespostaDTO(RespostaEntity dados) {

        this(dados.getId(),
                dados.getDataCriacao(),
                dados.getUsuario().getNome(),
                dados.getTopico().getMensagem(),
                dados.getResposta(),
                new UsuarioSimplesDTO(dados));
    }
}
