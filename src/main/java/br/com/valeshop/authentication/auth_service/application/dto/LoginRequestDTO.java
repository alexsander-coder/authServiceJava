package br.com.valeshop.authentication.auth_service.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

  private String username; // vai mapear para NM_LOGIN
  private String password; // vai mapear para DS_PASS

}
