package com.hocjava_springboot.security_tayjava.dto.request;

import com.hocjava_springboot.security_tayjava.utils.enums.Platform;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import lombok.Getter;

@Getter
public class SignInRequest implements Serializable {

  @NotBlank(message = "username must be not null")
  private String username;

  @NotBlank(message = "username must be not blank")
  private String password;

  @NotNull(message = "username must be not null")
  private Platform platform;

  private String deviceToken;

}

