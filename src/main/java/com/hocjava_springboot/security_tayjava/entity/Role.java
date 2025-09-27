package com.hocjava_springboot.security_tayjava.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_role")
public class Role extends AbstractEntity<Long> {

  private String name;

  private String description;

  /* N-N với Permission qua bảng trung gian RoleHasPermission */
  @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<RoleHasPermission> rolePermissions = new HashSet<>();

  /* N-N với User qua UserHasRole */
  @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<UserHasRole> userRoles = new HashSet<>();


}
