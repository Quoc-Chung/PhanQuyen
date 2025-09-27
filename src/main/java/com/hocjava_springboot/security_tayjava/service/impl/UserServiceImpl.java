package com.hocjava_springboot.security_tayjava.service.impl;

import com.hocjava_springboot.security_tayjava.dto.request.UserRequestDTO;
import com.hocjava_springboot.security_tayjava.dto.response.UserDetailResponse;
import com.hocjava_springboot.security_tayjava.entity.User;
import com.hocjava_springboot.security_tayjava.service.UserService;
import com.hocjava_springboot.security_tayjava.utils.enums.UserStatus;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl  implements UserService {

  @Override
  public User createUser(UserRequestDTO request) {
    return null;
  }

  @Override
  public User updateUser(Long userId, UserRequestDTO request) {
    return null;
  }

  @Override
  public User changeStatus(Long userId, UserStatus status) {
    return null;
  }

  @Override
  public UserDetailResponse getUser(Long userId) {
    return null;
  }

  @Override
  public List<UserDetailResponse> getAllUsers() {
    return List.of();
  }


  @Override
  public Page<UserDetailResponse> getAllUsersPagination(int pageNumberStart, int pageSize) {
    return null;
  }


  @Override
  public void deleteUser(Long userId) {

  }

  @Override
  public List<String> getGrantAuthority(Long userId) {
    return List.of();
  }

  @Override
  public List<String> findAllRolesByUserId(Long userId) {
    return List.of();
  }

}
