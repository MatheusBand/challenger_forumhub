package com.matheus.forumhub.ForumHub.domain;

import com.matheus.forumhub.ForumHub.Dto.DtoNovaResposta;
import com.matheus.forumhub.ForumHub.Dto.EditarRespostaDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "resposta")
public class RespostaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "A resposta não pode ser nula")
    private String resposta;
    private LocalDateTime dataCriacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private UsuarioEntity usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topico_id")
    private TopicosEntity topico;


    public RespostaEntity(TopicosEntity topico, UsuarioEntity usuario, DtoNovaResposta dados) {

        this.topico = topico;
        this.usuario = usuario;
        this.resposta = dados.resposta();
        this.dataCriacao = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
    }

    public void editarTopico(EditarRespostaDto dados) {
        if (dados.resposta() != null) {
            this.resposta = dados.resposta();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getResposta() {
        return resposta;
    }

    public void setResposta(String resposta) {
        this.resposta = resposta;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public UsuarioEntity getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioEntity usuario) {
        this.usuario = usuario;
    }

    public TopicosEntity getTopico() {
        return topico;
    }

    public void setTopico(TopicosEntity topico) {
        this.topico = topico;
    }
}
