package br.com.valeshop.authentication.auth_service.infrastructure.web;

import br.com.valeshop.authentication.auth_service.application.dto.PasswordResetDTO;
import br.com.valeshop.authentication.auth_service.application.service.PasswordRecoveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/password-recovery")
@RequiredArgsConstructor
public class PasswordRecoveryController {

  private final PasswordRecoveryService passwordRecoveryService;

  /**
   * Etapa 1 - Solicita envio do OTP
   */
  @PostMapping("/request")
  public ResponseEntity<?> requestPasswordRecovery(@RequestParam String username) {
    passwordRecoveryService.requestPasswordRecovery(username);
    return ResponseEntity.ok(Map.of("message", "OTP enviado com sucesso"));
  }

  /**
   * Etapa 2 - Valida OTP
   */
  @PostMapping("/validate")
  public ResponseEntity<?> validateOtp(
      @RequestParam String username,
      @RequestParam String otpCode) {
    boolean valid = passwordRecoveryService.validateOtp(username, otpCode);
    if (valid) {
      return ResponseEntity.ok(Map.of("message", "OTP válido"));
    } else {
      return ResponseEntity.badRequest().body(Map.of("error", "OTP inválido ou expirado"));
    }
  }

  /**
   * Etapa 3 - Redefinir senha
   */
  @PostMapping("/reset")
  public ResponseEntity<?> resetPassword(@RequestBody PasswordResetDTO request) {
    passwordRecoveryService.resetPassword(request);
    return ResponseEntity.ok(Map.of("message", "Senha redefinida com sucesso"));
  }
}
