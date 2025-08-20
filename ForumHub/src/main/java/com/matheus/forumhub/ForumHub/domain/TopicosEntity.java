package com.matheus.forumhub.ForumHub.domain;

import com.matheus.forumhub.ForumHub.Dto.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Table(name = "topicos")
@Entity
public class TopicosEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensagem;
    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING)
    private EstadoDoTopicoEnum status;

    @Enumerated(EnumType.STRING)
    private CursoEnum curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario")
    private UsuarioEntity usuario;

    @OneToMany(mappedBy = "topico", fetch = FetchType.LAZY)
    private List<RespostaEntity> respostas;

    public TopicosEntity(String titulo, String mensagem, CursoEnum curso, UsuarioEntity usuario) {

        this.titulo = titulo;
        this.mensagem = mensagem;
        this.dataCriacao = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
        this.status = EstadoDoTopicoEnum.NAO_REPONDIDA;
        this.curso = curso;
        this.usuario = usuario;
    }


    public void editarTopico(EditarTopicoDto dados) {
        if (dados.titulo() != null){
            this.titulo = dados.titulo();
        }
        if (dados.mensagem() != null){
            this.mensagem = dados.mensagem();
        }
        if (dados.status() != null){
            this.status = dados.status();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public EstadoDoTopicoEnum getStatus() {
        return status;
    }

    public void setStatus(EstadoDoTopicoEnum status) {
        this.status = status;
    }

    public CursoEnum getCurso() {
        return curso;
    }

    public void setCurso(CursoEnum curso) {
        this.curso = curso;
    }

    public UsuarioEntity getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioEntity usuario) {
        this.usuario = usuario;
    }

    public List<RespostaEntity> getRespostas() {
        return respostas;
    }

    public void setRespostas(List<RespostaEntity> respostas) {
        this.respostas = respostas;
    }
}
