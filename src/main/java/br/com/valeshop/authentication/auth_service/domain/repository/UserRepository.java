package br.com.valeshop.authentication.auth_service.domain.repository;

import br.com.valeshop.authentication.auth_service.domain.entity.User;
import br.com.valeshop.authentication.auth_service.domain.entity.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, UserId> {

  Optional<User> findByLogin(String login);

  @Transactional
  @Modifying
  @Query("UPDATE User u SET u.password = :jwt WHERE u.login = :login")
  void updatePasswordWithJwt(String login, String jwt);
}
