package br.com.valeshop.authentication.auth_service.infrastructure.web;

import br.com.valeshop.authentication.auth_service.application.dto.FirstAccessRequestDTO;
import br.com.valeshop.authentication.auth_service.application.service.FirstAccessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/first-access")
@RequiredArgsConstructor
public class FirstAccessController {

  private final FirstAccessService firstAccessService;

  @PostMapping("/set-password")
  public ResponseEntity<String> setPassword(@RequestBody FirstAccessRequestDTO request) {
    firstAccessService.setFirstPassword(request);
    return ResponseEntity.ok("Senha definida com sucesso!");
  }
}
