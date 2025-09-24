package br.com.valeshop.authentication.auth_service.infrastructure.persistence.redis;

import br.com.valeshop.authentication.auth_service.domain.repository.OtpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;

@Repository
@RequiredArgsConstructor
public class OtpRepositoryImpl implements OtpRepository {

  private final StringRedisTemplate redisTemplate;
  private static final String PREFIX = "otp:";

  @Override
  public void saveOtp(String username, String otp, int expiration) {
    redisTemplate.opsForValue().set(PREFIX + username, otp, expiration, TimeUnit.SECONDS);
  }

  @Override
  public String getOtp(String username) {
    return redisTemplate.opsForValue().get(PREFIX + username);
  }

  @Override
  public void removeOtp(String username) {
    redisTemplate.delete(PREFIX + username);
  }
}
