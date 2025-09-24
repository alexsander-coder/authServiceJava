package br.com.valeshop.authentication.auth_service.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import br.com.valeshop.authentication.auth_service.domain.repository.OtpRepository;

import java.security.SecureRandom;

@Service
@RequiredArgsConstructor
public class OtpService {

  private final OtpRepository otpRepository;

  private static final int OTP_LENGTH = 6; // 6 dígitos
  private static final int EXPIRATION = 300; // 5 minutos em segundos

  private final SecureRandom random = new SecureRandom();

  /**
   * Gera um OTP de 6 dígitos e armazena com expiração
   */
  public String generateOtp(String username) {
    String otp = String.format("%06d", random.nextInt(999999));
    otpRepository.saveOtp(username, otp, EXPIRATION);
    return otp;
  }

  /**
   * Valida se o OTP é correto e ainda está válido
   */
  public boolean validateOtp(String username, String otpCode) {
    String storedOtp = otpRepository.getOtp(username);
    return storedOtp != null && storedOtp.equals(otpCode);
  }

  /**
   * Remove o OTP após uso
   */
  public void clearOtp(String username) {
    otpRepository.removeOtp(username);
  }
}
