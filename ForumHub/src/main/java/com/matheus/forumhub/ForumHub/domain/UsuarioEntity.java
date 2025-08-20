package com.matheus.forumhub.ForumHub.domain;

import com.matheus.forumhub.ForumHub.Dto.DadosEdicaoDeUsuarioDto;
import com.matheus.forumhub.ForumHub.Dto.DadosNovoUsuarioDto;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "usuario")
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String senha;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<TopicosEntity> topicos;

    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
    private List<RespostaEntity> respostas;

    public UsuarioEntity(DadosNovoUsuarioDto dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.senha = dados.senha();
    }

    public void editarUsuario(DadosEdicaoDeUsuarioDto dados) {

        if (dados.nome() != null){
            this.nome = dados.nome();
        }
        if (dados.email() != null){
            this.email = dados.email();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public List<TopicosEntity> getTopicos() {
        return topicos;
    }

    public void setTopicos(List<TopicosEntity> topicos) {
        this.topicos = topicos;
    }

    public List<RespostaEntity> getRespostas() {
        return respostas;
    }

    public void setRespostas(List<RespostaEntity> respostas) {
        this.respostas = respostas;
    }
}
