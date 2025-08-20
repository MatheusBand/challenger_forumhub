package com.matheus.forumhub.ForumHub.controller;

import com.matheus.forumhub.ForumHub.Dto.DadosEdicaoDeUsuarioDto;
import com.matheus.forumhub.ForumHub.Dto.DadosNovoUsuarioDto;
import com.matheus.forumhub.ForumHub.Dto.ListagemDeDadosUsuariosDto;
import com.matheus.forumhub.ForumHub.domain.UsuarioEntity;
import com.matheus.forumhub.ForumHub.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public ResponseEntity<Page<ListagemDeDadosUsuariosDto>> listaUsuario(
            @PageableDefault(size = 10, sort = {"nome", "id"})
            Pageable paginacao){

        var objeto = usuarioRepository.findAll(paginacao)
                .map(ListagemDeDadosUsuariosDto::new);

        return ResponseEntity.ok(objeto);
    }

    @Transactional
    @PostMapping
    public ResponseEntity<DadosNovoUsuarioDto> novoUsuario(@RequestBody
                                                           @Valid DadosNovoUsuarioDto dados,
                                                           UriComponentsBuilder uriBulder){

        var usuario = usuarioRepository.save(new UsuarioEntity(dados));

        var uri = uriBulder.path("/topicos/{id}").buildAndExpand(usuario.getId()).toUri();

        return ResponseEntity.created(uri).body(dados);
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<DadosEdicaoDeUsuarioDto> editarUsuario(@PathVariable Long id,
                                                                 @RequestBody @Valid DadosEdicaoDeUsuarioDto dados){

        if (usuarioRepository.existsById(id)){
            var usuario = usuarioRepository.getReferenceById(id);

            usuario.editarUsuario(dados);

            return ResponseEntity.ok(new DadosEdicaoDeUsuarioDto(dados.nome(), dados.email()));
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity dasativarUsuario(@PathVariable Long id){

        if (usuarioRepository.existsById(id)){
            usuarioRepository.deleteById(id);
        }else {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
