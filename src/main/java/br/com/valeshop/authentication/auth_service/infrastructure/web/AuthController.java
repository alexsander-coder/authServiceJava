package br.com.valeshop.authentication.auth_service.infrastructure.web;

import br.com.valeshop.authentication.auth_service.application.dto.LoginRequestDTO;
import br.com.valeshop.authentication.auth_service.application.dto.LoginResponseDTO;
import br.com.valeshop.authentication.auth_service.application.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  @PostMapping("/login")
  public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
    LoginResponseDTO response = authService.authenticate(request);
    return ResponseEntity.ok(response);
  }
}
