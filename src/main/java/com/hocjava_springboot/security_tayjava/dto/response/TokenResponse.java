package com.hocjava_springboot.security_tayjava.dto.response;

import java.io.Serializable;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TokenResponse implements Serializable {

  /*- Trả về access token -*/
  private String accessToken;

  /*- Trả về refresh token -*/
  private String refreshToken;

  private Long userId;

}
