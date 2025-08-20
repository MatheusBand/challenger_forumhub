package com.matheus.forumhub.ForumHub.controller;


import com.matheus.forumhub.ForumHub.Dto.*;
import com.matheus.forumhub.ForumHub.domain.TopicosEntity;
import com.matheus.forumhub.ForumHub.repository.TopicosRepository;
import com.matheus.forumhub.ForumHub.repository.UsuarioRepository;
import com.matheus.forumhub.ForumHub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.awt.print.Pageable;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicosRepository topicosRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TopicoService topicoService;

    @GetMapping
    public ResponseEntity<Page<ListagemDeDadosTopicosDto>> listarTopicos(
            @PageableDefault(size = 10, sort = {"dataCriacao"},
                    direction = Sort.Direction.ASC) Pageable paginacao){

        var objeto =  topicosRepository.findAll((org.springframework.data.domain.Pageable) paginacao)
                .map(ListagemDeDadosTopicosDto::new);

        return ResponseEntity.ok(objeto);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhaTopico(@PathVariable Long id) {

        var topico = topicosRepository.getReferenceById(id);
        var usuario = topico.getUsuario();
        var usuarioNome = usuario.getNome();

        var respostasDTO = topico.getRespostas().stream()
                .map(RespostaDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(new DetalhaTopicoDTO(topico, usuarioNome, respostasDTO));
    }

    @PostMapping
    public ResponseEntity<DadosNovoTopicoDto> criarNovoTopico(@RequestBody
                                                              @Valid DadosNovoTopicoDto dadosNovoTopicoDto,
                                                              UriComponentsBuilder uriBulder) {

        var usuario = usuarioRepository.getReferenceById(dadosNovoTopicoDto.id_usuario());
        TopicosEntity novoTopico = topicoService.criarNovoTopico(dadosNovoTopicoDto, usuario);

        var uri = uriBulder.path("/topicos/{id}").buildAndExpand(novoTopico.getId()).toUri();

        return ResponseEntity.created(uri).body(dadosNovoTopicoDto);
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<RespostaEditaTopicoDTO> editarTopico(
            @PathVariable Long id,
            @RequestBody @Valid EditarTopicoDto dados){

        if (topicosRepository.existsById(id)){
            var topico = topicosRepository.getReferenceById(id);
            topico.editarTopico(dados);

            return ResponseEntity.ok(new RespostaEditaTopicoDTO(topico));
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity dasativartopico(@PathVariable Long id){

        if (topicosRepository.existsById(id)){
            topicosRepository.deleteById(id);
        }else {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
