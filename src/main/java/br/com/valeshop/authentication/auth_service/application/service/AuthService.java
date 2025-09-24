package br.com.valeshop.authentication.auth_service.application.service;

import br.com.valeshop.authentication.auth_service.application.dto.LoginRequestDTO;
import br.com.valeshop.authentication.auth_service.application.dto.LoginResponseDTO;
import br.com.valeshop.authentication.auth_service.domain.entity.User;
import br.com.valeshop.authentication.auth_service.domain.repository.UserRepository;
import br.com.valeshop.authentication.auth_service.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final JwtUtil jwtUtil;
  private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  @Transactional(readOnly = true)
  public LoginResponseDTO authenticate(LoginRequestDTO request) {
    // Buscar usuário pelo login
    User user = userRepository.findByLogin(request.getUsername())
        .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

    // Validar senha real (BCrypt)
    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
      throw new RuntimeException("Credenciais inválidas");
    }

    // Gerar token JWT (não salvar no banco!)
    String token = jwtUtil.generateToken(user.getLogin());

    // Retornar DTO com o token
    return new LoginResponseDTO(token, "Bearer", jwtUtil.getExpirationInSeconds());
  }

}
