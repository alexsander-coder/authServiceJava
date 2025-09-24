package br.com.valeshop.authentication.auth_service.infrastructure.persistence.jpa;

import br.com.valeshop.authentication.auth_service.domain.entity.User;
import br.com.valeshop.authentication.auth_service.domain.entity.UserId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<User, UserId> {
  Optional<User> findByLogin(String login);
}
