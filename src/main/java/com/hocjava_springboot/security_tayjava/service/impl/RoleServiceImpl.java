package com.hocjava_springboot.security_tayjava.service.impl;

import com.hocjava_springboot.security_tayjava.dto.response.RoleResponse;
import com.hocjava_springboot.security_tayjava.service.RoleService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

  @Override
  public List<RoleResponse> getAllRoleByUserId(Long userId) {
    return List.of();
  }
}
