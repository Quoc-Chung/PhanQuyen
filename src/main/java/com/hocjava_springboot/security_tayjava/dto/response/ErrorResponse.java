package com.hocjava_springboot.security_tayjava.dto.response;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse<T> implements Serializable {
  private ResponseStatus status;
  private T data;


}
