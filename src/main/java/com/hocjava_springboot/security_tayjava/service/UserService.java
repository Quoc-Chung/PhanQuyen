package com.hocjava_springboot.security_tayjava.service;

import com.hocjava_springboot.security_tayjava.dto.request.UserRequestDTO;
import com.hocjava_springboot.security_tayjava.dto.response.UserDetailResponse;
import com.hocjava_springboot.security_tayjava.entity.User;
import com.hocjava_springboot.security_tayjava.utils.enums.UserStatus;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import java.util.List;

public interface UserService {

  User  createUser(UserRequestDTO request);

  User  updateUser(Long userId, UserRequestDTO request);

  User  changeStatus(Long userId, UserStatus status);

  void deleteUser(Long userId);

  UserDetailResponse getUser(Long userId);

  List<UserDetailResponse> getAllUsers();

  List<String> getGrantAuthority(Long userId);

  List<String> findAllRolesByUserId (Long userId);

  Page<UserDetailResponse> getAllUsersPagination(int pageNumberStart, @Min(10) int pageSize);



}
