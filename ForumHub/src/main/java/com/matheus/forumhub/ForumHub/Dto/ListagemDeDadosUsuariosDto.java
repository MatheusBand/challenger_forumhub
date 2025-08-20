package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.UsuarioEntity;
import jakarta.validation.constraints.Email;

public record ListagemDeDadosUsuariosDto(Long id,
                                         String nome,

                                         @Email(message = "Por padrão deve ser um email")
                                         String email
) {
    public ListagemDeDadosUsuariosDto(UsuarioEntity usuario){

        this(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }
}
