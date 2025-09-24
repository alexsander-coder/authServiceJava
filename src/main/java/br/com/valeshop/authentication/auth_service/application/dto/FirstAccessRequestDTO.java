package br.com.valeshop.authentication.auth_service.application.dto;

import lombok.Data;

@Data
public class FirstAccessRequestDTO {
  private String username;
  private String rawPassword;
}
