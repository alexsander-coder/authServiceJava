package br.com.valeshop.authentication.auth_service.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
  private String accessToken;
  private String tokenType;
  private long expiresIn;
}
