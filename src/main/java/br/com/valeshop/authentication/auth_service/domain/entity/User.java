package br.com.valeshop.authentication.auth_service.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_USER", schema = "VLS_MOB_APP")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

  @EmbeddedId
  private UserId id;

  @Column(name = "COD_USER", nullable = false)
  private Long codUser;

  @Column(name = "NM_USER", nullable = false)
  private String name;

  @Column(name = "ID_COMPANY", nullable = false)
  private Long companyId;

  @Column(name = "DS_MAIL")
  private String email;

  @Column(name = "NM_LOGIN")
  private String login;

  @Column(name = "DS_PASS")
  private String password;

  @Column(name = "NR_PHONE")
  private String phone;

  @Column(name = "NR_PHONE_MOBILE")
  private String mobilePhone;

  @Column(name = "DT_BIRTHDAY")
  private java.time.LocalDate birthday;

  @Column(name = "DT_UPDATE")
  private java.time.LocalDateTime updatedAt;

  @Column(name = "OTP_CODE")
  private String otpCode;

  @Column(name = "OTP_KEY")
  private String otpKey;
}
