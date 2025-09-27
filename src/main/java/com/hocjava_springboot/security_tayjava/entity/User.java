package com.hocjava_springboot.security_tayjava.entity;

import com.hocjava_springboot.security_tayjava.utils.enums.Gender;
import com.hocjava_springboot.security_tayjava.utils.enums.UserStatus;
import com.hocjava_springboot.security_tayjava.utils.enums.UserType;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_user")
public class User extends AbstractEntity<Long>  implements UserDetails {

  private String firstName;

  private String lastName;

  @Temporal(TemporalType.DATE)
  private Date dateOfBirth;

  @Enumerated(EnumType.STRING)
  private Gender gender;

  private String phone;

  private String email;

  @Column(unique = true, nullable = false)
  private String username;

  private String password;

  @Enumerated(EnumType.STRING)
  private UserType type;

  @Enumerated(EnumType.STRING)
  private UserStatus status;

  /* 1-N */
  @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "user")
  private Set<Address> addresses = new HashSet<>();

  /* Quan hệ N-N với Role thông qua bảng trung gian UserHasRole */
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<UserHasRole> userRoles = new HashSet<>();

  /* Quan hệ N-N với Group thông qua bảng GroupHasUser */
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<GroupHasUser> groupUsers = new HashSet<>();


  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {

    return null;
  }

  @Override
  public boolean isAccountNonExpired() { return true; }

  @Override
  public boolean isAccountNonLocked() { return true; }

  @Override
  public boolean isCredentialsNonExpired() { return true; }

  @Override
  public boolean isEnabled() { return status == UserStatus.ACTIVE;
  }
}
