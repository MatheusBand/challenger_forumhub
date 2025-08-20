package com.matheus.forumhub.ForumHub.Dto;

import com.matheus.forumhub.ForumHub.domain.EstadoDoTopicoEnum;

public record EditarTopicoDto(String titulo,
                              String mensagem,
                              EstadoDoTopicoEnum status) {
}
