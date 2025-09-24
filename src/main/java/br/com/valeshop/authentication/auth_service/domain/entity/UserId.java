package br.com.valeshop.authentication.auth_service.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class UserId implements Serializable {

  @Column(name = "ID_USER")
  private Long userId;

  @Column(name = "IND_TYPE")
  private Integer type;
}
