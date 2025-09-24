package br.com.valeshop.authentication.auth_service.application.service;

import br.com.valeshop.authentication.auth_service.application.dto.PasswordResetDTO;
import br.com.valeshop.authentication.auth_service.domain.entity.User;
import br.com.valeshop.authentication.auth_service.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PasswordRecoveryService {

  private final UserRepository userRepository;
  private final OtpService otpService;
  private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  /**
   * Etapa 1 - Envia o OTP para o usuário
   */
  public void requestPasswordRecovery(String username) {
    User user = userRepository.findByLogin(username)
        .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

    // Gera e salva OTP via OtpService
    String otp = otpService.generateOtp(username);

    // Aqui você pode enviar por e-mail/SMS (simulação)
    System.out.println("OTP para " + username + ": " + otp);
  }

  /**
   * Etapa 2 - Valida o OTP recebido
   */
  public boolean validateOtp(String username, String otpCode) {
    return otpService.validateOtp(username, otpCode);
  }

  /**
   * Etapa 3 - Redefine a senha do usuário
   */
  @Transactional
  public void resetPassword(PasswordResetDTO request) {
    if (!otpService.validateOtp(request.getUsername(), request.getOtpCode())) {
      throw new RuntimeException("OTP inválido ou expirado");
    }

    User user = userRepository.findByLogin(request.getUsername())
        .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

    String encoded = passwordEncoder.encode(request.getNewPassword());
    user.setPassword(encoded);

    userRepository.save(user);

    // remove OTP usado
    otpService.clearOtp(request.getUsername());
  }
}
