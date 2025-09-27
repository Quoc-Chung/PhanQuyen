package com.hocjava_springboot.security_tayjava.service;


import com.hocjava_springboot.security_tayjava.dto.response.RoleResponse;
import java.util.List;

public interface RoleService {
  List<RoleResponse> getAllRoleByUserId(Long userId);
}
