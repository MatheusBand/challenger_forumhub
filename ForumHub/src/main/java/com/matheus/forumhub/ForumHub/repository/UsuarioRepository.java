package com.matheus.forumhub.ForumHub.repository;

import com.matheus.forumhub.ForumHub.domain.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
}
