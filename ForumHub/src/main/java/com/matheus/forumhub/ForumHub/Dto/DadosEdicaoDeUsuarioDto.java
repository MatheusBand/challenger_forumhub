package com.matheus.forumhub.ForumHub.Dto;

import jakarta.validation.constraints.Email;

public record DadosEdicaoDeUsuarioDto(String nome,

                                      @Email(message = "Por padrão deve ser um email")
                                      String email) {
}
