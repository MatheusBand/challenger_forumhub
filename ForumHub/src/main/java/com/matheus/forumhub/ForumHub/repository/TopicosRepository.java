package com.matheus.forumhub.ForumHub.repository;

import com.matheus.forumhub.ForumHub.domain.TopicosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicosRepository extends JpaRepository<TopicosEntity, Long> {

    boolean existsByTituloAndMensagem(String titulo, String mensagem);
}
