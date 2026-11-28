package ru.cert.certificationserver.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;
import ru.cert.certificationserver.model.entity.*;
import ru.cert.certificationserver.model.enums.UserRoleNameEnum;
import ru.cert.certificationserver.model.enums.UserSystemStatusNameEnum;
import ru.cert.certificationserver.repository.UserRoleRepository;
import ru.cert.certificationserver.repository.UserSystemStatusRepository;

@Component
public class UserReferenceResolver {
  private final UserSystemStatusRepository userSystemStatusRepository;
  private final UserRoleRepository userRoleRepository;

  public UserReferenceResolver(UserSystemStatusRepository userSystemStatusRepository, UserRoleRepository userRoleRepository) {
    this.userSystemStatusRepository = userSystemStatusRepository;
    this.userRoleRepository = userRoleRepository;
  }


  public UserSystemStatusEntity userSystemStatus(UserSystemStatusNameEnum status) {
    return userSystemStatusRepository.findByName(status)
        .orElseThrow(() ->
            new EntityNotFoundException("User system status not found: " + status)
        );
  }

  public RoleEntity getUserRole(UserRoleNameEnum role) {
    return userRoleRepository.findByName(role)
        .orElseThrow(() ->
            new EntityNotFoundException("User role not found: " + role)
        );
  }
}
