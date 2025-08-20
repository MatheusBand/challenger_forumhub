package com.matheus.forumhub.ForumHub.repository;

import com.matheus.forumhub.ForumHub.domain.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface AdminRepository extends JpaRepository<AdminEntity, Long> {

    UserDetails findByLogin(String login);
}
