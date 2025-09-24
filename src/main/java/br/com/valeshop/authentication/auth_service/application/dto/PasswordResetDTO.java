package br.com.valeshop.authentication.auth_service.application.dto;

import lombok.Data;

@Data
public class PasswordResetDTO {
  private String username; // login ou identificador do usuário
  private String otpCode; // código OTP recebido
  private String newPassword; // nova senha
}
