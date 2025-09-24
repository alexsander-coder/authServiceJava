package br.com.valeshop.authentication.auth_service.domain.repository;

public interface OtpRepository {
  void saveOtp(String username, String otp, int expirationSeconds);

  String getOtp(String username);

  void removeOtp(String username);
}