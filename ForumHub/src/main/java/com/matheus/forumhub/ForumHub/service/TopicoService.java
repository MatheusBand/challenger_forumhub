package com.matheus.forumhub.ForumHub.service;

import com.matheus.forumhub.ForumHub.Dto.DadosNovoTopicoDto;
import com.matheus.forumhub.ForumHub.domain.TopicosEntity;
import com.matheus.forumhub.ForumHub.domain.UsuarioEntity;
import com.matheus.forumhub.ForumHub.repository.TopicosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    @Autowired
    private TopicosRepository topicosRepository;

    public void validarTopicoDuplicado(DadosNovoTopicoDto dadosNovoTopicoDto) {

        boolean exists = topicosRepository.existsByTituloAndMensagem(
                dadosNovoTopicoDto.titulo(), dadosNovoTopicoDto.mensagem());
        if (exists) {
            throw new RuntimeException("Tópico duplicado: título e mensagem já existem.");
        }
    }

    public TopicosEntity criarNovoTopico(
            DadosNovoTopicoDto dadosNovoTopicoDto,
            UsuarioEntity usuario) {

        validarTopicoDuplicado(dadosNovoTopicoDto);

        TopicosEntity novoTopico = new TopicosEntity(
                dadosNovoTopicoDto.titulo(),
                dadosNovoTopicoDto.mensagem(),
                dadosNovoTopicoDto.curso(),
                usuario);

        return topicosRepository.save(novoTopico);
    }
}
