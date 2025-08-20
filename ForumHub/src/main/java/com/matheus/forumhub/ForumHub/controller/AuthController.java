package com.matheus.forumhub.ForumHub.controller;


import com.matheus.forumhub.ForumHub.Dto.EnvioAtenticacaoDTO;
import com.matheus.forumhub.ForumHub.Dto.RespostaTokenJwtDTO;
import com.matheus.forumhub.ForumHub.domain.AdminEntity;
import com.matheus.forumhub.ForumHub.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity efeturarLogin(@RequestBody @Valid EnvioAtenticacaoDTO dados){

        var autenticateToken = new UsernamePasswordAuthenticationToken(
                dados.login(),
                dados.senha());

        var autenticacao = manager.authenticate(autenticateToken);

        var tokenJWT = tokenService.gerarToken((AdminEntity) autenticacao.getPrincipal());

        return ResponseEntity.ok(new RespostaTokenJwtDTO(tokenJWT));
    }
}