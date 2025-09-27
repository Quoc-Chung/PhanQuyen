package com.hocjava_springboot.security_tayjava.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignUpRequest {
  private String firstName;
  private String lastName;
  private String email;
  private String username;
  private String password;
  private String phone;
}