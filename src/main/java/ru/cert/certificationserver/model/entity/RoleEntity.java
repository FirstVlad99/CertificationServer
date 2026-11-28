package ru.cert.certificationserver.model.entity;

import jakarta.persistence.*;
import ru.cert.certificationserver.model.enums.UserRoleNameEnum;

@Entity
@Table(name = "roles")
public class RoleEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Enumerated(EnumType.STRING)
  @Column(name = "name")
  private UserRoleNameEnum name;

  public RoleEntity() {}

  public RoleEntity(Integer id, UserRoleNameEnum name) {
    this.id = id;
    this.name = name;
  }

  public Integer getId() {
    return id;
  }

  public RoleEntity(UserRoleNameEnum name) {
    this.name = name;
  }

  public UserRoleNameEnum getName() {
    return name;
  }

  public void setName(UserRoleNameEnum name) {
    this.name = name;
  }

  public void setId(Integer id) {
    this.id = id;
  }
}
