package com.hocjava_springboot.security_tayjava.dto.response;

import com.hocjava_springboot.security_tayjava.utils.enums.Gender;
import com.hocjava_springboot.security_tayjava.utils.enums.UserStatus;
import java.io.Serializable;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailResponse implements Serializable {
  private Long id;

  private String firstName;

  private String lastName;

  private String email;

  private String phone;

  private Date dateOfBirth;

  private Gender gender;

  private String username;

  private String type;

  private UserStatus status;

}