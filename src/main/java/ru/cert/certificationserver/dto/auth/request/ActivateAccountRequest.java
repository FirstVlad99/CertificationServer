package ru.cert.certificationserver.dto.auth.request;

import jakarta.validation.constraints.NotBlank;
import ru.cert.certificationserver.model.enums.UserRoleNameEnum;

// Не указан role, т.к. по умолчанию все новые пользователи не могут состоять в организации
public class ActivateAccountRequest{
  @NotBlank(message = "Code must not be blank") String code;
  static final String role = UserRoleNameEnum.CUSTOMER.name();

  public ActivateAccountRequest(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }

  public String getRole() {
    return role;
  }
}
