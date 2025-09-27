package com.hocjava_springboot.security_tayjava.controller;

import com.hocjava_springboot.security_tayjava.dto.request.UserRequestDTO;
import com.hocjava_springboot.security_tayjava.dto.response.ResponseData;
import com.hocjava_springboot.security_tayjava.dto.response.RoleResponse;
import com.hocjava_springboot.security_tayjava.dto.response.UserDetailResponse;
import com.hocjava_springboot.security_tayjava.entity.User;
import com.hocjava_springboot.security_tayjava.exceptions.ResErrorCode;
import com.hocjava_springboot.security_tayjava.exceptions.ResException;
import com.hocjava_springboot.security_tayjava.service.RoleService;
import com.hocjava_springboot.security_tayjava.service.UserService;
import com.hocjava_springboot.security_tayjava.utils.enums.UserStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Validated
@Slf4j
@RequiredArgsConstructor
@Tag(name = "User API", description = "Các API quản lý người dùng: tạo, sửa, xóa, lấy thông tin...")
public class UserController {

  private final UserService userService;
  private final RoleService roleService;


  /*- create user -*/
  @Operation(method = "POST", summary = "Add new user", description = "Send a request via this API to create new user")
  @PostMapping(value = "/")
  public ResponseData<User> addUser(@Valid @RequestBody UserRequestDTO request) {
    User user = userService.createUser(request);
    return new ResponseData<>(HttpStatus.CREATED.value(),"USER CREATE SUCCESS",user);
  }


  /*- update user -*/
  @Operation(summary = "Update user", description = "Send a request via this API to update user")
  @PutMapping("/{userId}")
  public ResponseData<User> updateUser(@PathVariable @Min(1) Long userId, @Valid @RequestBody UserRequestDTO request) {
    log.info("Request update userId={}", userId);

    try {
      userService.updateUser(userId, request);
    return new ResponseData<>(HttpStatus.ACCEPTED.value(), "USER UPDATE SUCCESS");
    } catch (Exception e) {
      log.error("errorMessage={}", e.getMessage(), e.getCause());
      throw new ResException(ResErrorCode.USER_UPDATE_FAILD);
    }
  }



  /*- Updata trạng thái user -*/
  @Operation(summary = "Change status of user", description = "Send a request via this API to change status of user")
  @PatchMapping("/{userId}")
  public ResponseData<?> updateStatus(@Min(1) @PathVariable Long userId, @RequestParam UserStatus status) {
    log.info("Request change status, userId={}", userId);

    try {
      userService.changeStatus(userId, status);
      return new ResponseData<>(HttpStatus.ACCEPTED.value(), "USER UPDATE STATUS SUCCESS");
    } catch (Exception e) {
      log.error("errorMessage={}", e.getMessage(), e.getCause());
      throw new ResException(ResErrorCode.USER_UPDATE_FAILD);
    }
  }

  /*- Xóa đi một user  -*/
  @Operation(summary = "Delete user permanently", description = "Send a request via this API to delete user permanently")
  @DeleteMapping("/{userId}")
  public ResponseData<?> deleteUser(@PathVariable @Min(value = 1, message = "userId must be greater than 0") long userId) {
    log.info("Request delete userId={}", userId);

    try {
      userService.deleteUser(userId);
    return new ResponseData<>(HttpStatus.NO_CONTENT.value(), "USER DELETE SUCCESS");
    } catch (Exception e) {
      log.error("errorMessage={}", e.getMessage(), e.getCause());
      throw new ResException(ResErrorCode.USER_DELETE_FAILD);
    }
  }

  /*- Lấy ra một user  -*/
  @Operation(summary = "Get user detail", description = "Send a request via this API to get user information")
  @GetMapping("/{userId}")
  public ResponseData<UserDetailResponse> getUser(@PathVariable @Min(1) long userId) {
    log.info("Request get user detail, userId={}", userId);

    try {
      UserDetailResponse user = userService.getUser(userId);
      return new ResponseData<>(HttpStatus.OK.value(), "user data by id {}",  user);
    } catch (Exception e) {
      log.error("errorMessage={}", e.getMessage(), e.getCause());
      throw new ResException(ResErrorCode.ENTITY_NOT_EXISTS);
    }
  }



 /* - Lấy tất cả user không phân trang  -*/
  @Operation(summary = "Get All User", description = "Send a request via this API to get user list by pageNo and pageSize")
  @GetMapping("/list")
  public ResponseData<List<UserDetailResponse>> getAllUsers(@RequestParam(defaultValue = "0", required = false) int pageNo,
      @Min(10) @RequestParam(defaultValue = "20", required = false) int pageSize) {
    try {
      List<UserDetailResponse> users = userService.getAllUsers();
      return new ResponseData<>(HttpStatus.OK.value(), "users", users);
    } catch (Exception e) {
      log.error("errorMessage={}", e.getMessage(), e.getCause());
      throw new ResException(ResErrorCode.LIST_USER_NULL);
    }
  }


  /*- Danh sách quyền của user  -*/
  @Operation(summary = "grantAuthority infomation" , description = "Thong tin ve quyen cua mot nhan vien",
  responses = {
    @ApiResponse(responseCode = "200", description = "Trích xuất thông tin về quyền của user thành công"),
    @ApiResponse(responseCode = "404", description = "Không tìm thấy user")
  }
  )
  @GetMapping("/get-auth/{userId}")
  public ResponseData<List<String>> getGrantedAuthority(@PathVariable  Long userId) {
    try{
         List<String> authorities = userService.getGrantAuthority(userId);
         return new  ResponseData<>(HttpStatus.OK.value(), "Thong tin ve quyen cua nguoi co id = "+ userId , authorities);
    }catch(Exception e){
      log.error("errorMessage={}", e.getMessage(), e.getCause());
      throw new ResException(ResErrorCode.USER_NOT_ASSIGN_PERMISSTION);
    }
  }

  /*- Lấy ra danh sách role của user -*/
  @GetMapping("/get-role/{userId}")
  public ResponseData<List<RoleResponse>> getRoleUser(@PathVariable  Long userId) {
    try{
      List<RoleResponse> authorities  = new ArrayList<RoleResponse>();
      return new  ResponseData<>(HttpStatus.OK.value(), "Thong tin ve vai tro cua nguoi co id = "+ userId , authorities);
    }catch(Exception e){
      log.error("errorMessage={}", e.getMessage(), e.getCause());
      throw new ResException(ResErrorCode.ROLE_NOT_FOUND);
    }
  }



}