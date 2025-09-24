package br.com.valeshop.authentication.auth_service.application.service;

import br.com.valeshop.authentication.auth_service.application.dto.FirstAccessRequestDTO;
import br.com.valeshop.authentication.auth_service.domain.entity.User;
import br.com.valeshop.authentication.auth_service.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FirstAccessService {

  private final UserRepository userRepository;
  private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  public void setFirstPassword(FirstAccessRequestDTO request) {
    User user = userRepository.findByLogin(request.getUsername())
        .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

    if (user.getPassword() != null && !user.getPassword().isBlank()) {
      throw new IllegalStateException("Senha já foi definida para este usuário. Use o fluxo de recuperação de senha.");
    }

    String encoded = passwordEncoder.encode(request.getRawPassword());
    user.setPassword(encoded);

    userRepository.save(user);
  }
}
