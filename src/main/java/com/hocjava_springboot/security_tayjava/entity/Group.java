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
@Table(name = "tbl_group")
public class Group extends AbstractEntity<Integer> {

  private String name;

  private String description;

  @OneToOne
  @JoinColumn(name = "role_id")
  private Role role;

  @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<GroupHasUser> groupUsers = new HashSet<>();
}
