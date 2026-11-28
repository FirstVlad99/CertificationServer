package ru.cert.certificationserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.cert.certificationserver.model.entity.RoleEntity;
import ru.cert.certificationserver.model.enums.UserRoleNameEnum;

import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<RoleEntity, Integer> {
  Optional<RoleEntity> findByName(UserRoleNameEnum role);
}
