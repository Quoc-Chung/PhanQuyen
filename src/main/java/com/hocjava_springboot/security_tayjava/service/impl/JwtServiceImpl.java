package com.hocjava_springboot.security_tayjava.service.impl;
import com.hocjava_springboot.security_tayjava.service.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtServiceImpl implements JwtService {

  /**
   * Cấu hình các thông số tạo nên JWT
   * Dùng chung một khóa bí mật và công khai để tạo và giải mã JWT token
   */
  @Value("${jwt.expiryHour}")
  private long expiryHour;

  @Value("${jwt.expiryDay}")
  private long expiryDay;

  @Value("${jwt.accessKey}")
  private String accessKey;

  @Value("${jwt.refreshKey}")
  private String refreshKey;


}
