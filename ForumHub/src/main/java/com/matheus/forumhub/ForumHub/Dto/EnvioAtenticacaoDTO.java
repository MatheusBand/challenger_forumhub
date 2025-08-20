package com.matheus.forumhub.ForumHub.Dto;

import jakarta.validation.constraints.NotNull;

public record EnvioAtenticacaoDTO(@NotNull(message = "O login é obrigatório")
                                  String login,

                                  @NotNull(message = "A senha é obrigatória")
                                  String senha) {
}
