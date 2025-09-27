package com.hocjava_springboot.security_tayjava.exceptions;

import org.springframework.http.HttpStatus;

public enum ResErrorCode {
  //1. Trạng thái cơ bản
  SUCCESS(HttpStatus.OK, "200", "Thành công", "Success"),
  GENERAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "Thất bại",
      "An error occurred, please try again in a few minutes"),
  BAD_REQUEST(HttpStatus.BAD_REQUEST, "500", "Truyền sai tham số", "Passing wrong parameters"),
  INVALID_REQUEST(HttpStatus.BAD_REQUEST, "618", "Yêu cầu không hợp lệ", "Invalid request"),
  INVALID_DATA_FORMAT(HttpStatus.BAD_REQUEST, "713", "Định dạng dữ liệu không hợp lệ", "Invalid data format"),


  // Thao tác
  USER_UPDATE_FAILD (HttpStatus.BAD_REQUEST , "777", "Updata user invalid", "Invalid user update"),
  USER_DELETE_FAILD (HttpStatus.BAD_REQUEST , "778", "Delete user invalid", "Invalid user delete"),
  LIST_USER_NULL (HttpStatus.BAD_REQUEST , "777", "List user invalid", "Invalid list user"),
  USER_NOT_ASSIGN_PERMISSTION (HttpStatus.BAD_REQUEST , "777", "User not assign permission", "Invalid permission"),
  ROLE_NOT_FOUND(HttpStatus.BAD_REQUEST , "777", "Role not found", "Invalid role"),


  //2. Quyền truy cập & Xác thực (Authentication / Authorization)
  PERMISSION_DENIED(HttpStatus.OK, "201", "Quyền bị từ chối", "Permission Denied"),
  PERMISSION_DENIED_REMOVE_ACCOUNT(HttpStatus.UNAUTHORIZED, "202",
      "Liên hệ với người quản lý để thực hiện chức năng này", "Permission Denied"),
  UNAUTHORIZED(HttpStatus.BAD_REQUEST, "409", "Thông tin xác thực bị thiếu hoặc không chính xác",
      "Credentials are missing or incorrect"),
  INVALID_USER_PASS(HttpStatus.UNAUTHORIZED, "401",
      "Tài khoản hoặc mật khẩu không đúng", "The account or password is incorrect"),
  USER_INACTIVE(HttpStatus.UNAUTHORIZED, "401",
      "Tài khoản đã tạm khóa", "The account is temporarily locked"),
  ACCOUNT_BLOCKED(HttpStatus.FORBIDDEN, "616", "Tài khoản đã bị khóa", "This account is blocked"),
  ACCOUNT_DELETED(HttpStatus.BAD_REQUEST, "714", "Tài khoản đã bị xóa", "This account is removed"),


  //3. Quên mật khẩu / Đổi mật khẩu
  SAME_PASSWORD(HttpStatus.NOT_FOUND, "500", "Không được đặt mật khẩu giống mật khẩu cũ",
      "Cannot set a password that is the same as old password"),
  INVALID_PASSWORD(HttpStatus.BAD_REQUEST, "617", "Mật khẩu không hợp lệ", "Invalid password"),
  PASS_NOT_EQUAL(HttpStatus.BAD_REQUEST, "619", "Mật khẩu mới không được trùng với mật khẩu cũ",
      "The new password does not match the old password"),
  OLD_PASSWORD_NOT_VALID(HttpStatus.BAD_REQUEST, "620", "Mật khẩu cũ không đúng", "Old password is incorrect"),


  //4. Thực thể (Entity) & Dữ liệu
  ENTITY_NOT_EXISTS(HttpStatus.BAD_REQUEST, "404", "Thực thể không tồn tại", "Entity does not exist"),
  ENTITY_EXISTED(HttpStatus.BAD_REQUEST, "400", "Thực thể đã tồn tại", "Entity already exists"),
  ENTITY_NOT_ACTIVE(HttpStatus.BAD_REQUEST, "416", "Thực thể dừng hoạt động", "Entity not active"),
  DATE_NOT_VALID(HttpStatus.BAD_REQUEST, "500", "Thời gian truyền vào không hợp lệ", "Invalid input time"),


  //5. OTP & Xác minh (OTP Flow)
  CANT_SEND_OTP(HttpStatus.SERVICE_UNAVAILABLE, "601", "Lỗi khi gửi tin nhắn mã OTP", "Error sending OTP code message"),
  OTP_REFERENCE_ID_NOT_FOUND(HttpStatus.NOT_FOUND, "602", "Không tìm thấy mã tham chiếu OTP", "OTP reference code not found"),
  ERROR_SEND_OTP(HttpStatus.BAD_REQUEST, "603", "Gửi tin nhắn OTP không thành công", "Send OTP failed"),
  OTP_REFERENCE_ID_IS_REQUIRED(HttpStatus.BAD_REQUEST, "604", "Yêu cầu mã tham chiếu OTP", "Request OTP reference code"),
  MAXIMUM_OTP_GENERATION_REACHED(HttpStatus.BAD_REQUEST, "605", "Đã đạt tối đa số lần gửi OTP", "Maximum OTP generation reached"),
  CANT_INSTANT_REGENERATE_OTP_AFTER_CREATE(HttpStatus.BAD_REQUEST, "606", "Vui lòng không gửi lại quá nhanh", "Please do not resend too quickly"),
  OTP_USED(HttpStatus.BAD_REQUEST, "607", "Mã OTP đã được sử dụng", "OTP code already used"),
  OTP_EXPIRED(HttpStatus.BAD_REQUEST, "608", "Mã OTP đã hết hạn", "The OTP has expired"),
  INVALID_OTP_REGISTER_REQUEST(HttpStatus.BAD_REQUEST, "609", "Yêu cầu số điện thoại khi đăng ký", "Request phone number when registering"),
  INVALID_OTP_TYPE(HttpStatus.BAD_REQUEST, "610", "Kiểu OTP không hợp lệ", "Invalid OTP type"),
  INVALID_MOBILE_NUMBER_FORMAT(HttpStatus.BAD_REQUEST, "611", "Định dạng số điện thoại không hợp lệ", "Invalid phone number format"),
  OTP_VERIFICATION_FAIL(HttpStatus.BAD_REQUEST, "612", "Xác minh OTP không thành công", "OTP verification failed"),
  MAXIMUM_OTP_VERIFICATION_REACHED(HttpStatus.BAD_REQUEST, "615", "Đã đạt tối đa số lần xác minh OTP", "Maximum OTP verification reached"),
  MOBILE_BLOCKED(HttpStatus.FORBIDDEN, "616", "Số điện thoại bị chặn do quá nhiều OTP", "This mobile is blocked"),


  //6. Đăng ký / Tài khoản
  MOBILE_REGISTERED(HttpStatus.BAD_REQUEST, "613", "Số điện thoại đã được đăng ký", "Phone number already registered"),
  EMAIL_REGISTERED(HttpStatus.BAD_REQUEST, "613", "Email đã được đăng ký", "Email already registered"),
  MOBILE_NOT_REGISTERED(HttpStatus.BAD_REQUEST, "614", "Số điện thoại chưa được đăng ký", "Unregistered phone number"),
  EMAIL_NOT_REGISTERED(HttpStatus.BAD_REQUEST, "614", "Email chưa được đăng ký", "Email is not registered"),
  INVALID_EMAIL_FORMAT(HttpStatus.BAD_REQUEST, "711", "Định dạng email không hợp lệ", "Invalid email format"),


  // 7. Upload / File
  INVALID_IMAGE_TYPE(HttpStatus.BAD_REQUEST, "712", "Định dạng ảnh không hợp lệ", "Invalid image type");

  private final HttpStatus status;
  private final String code;
  private final String message;
  private final String label;

  ResErrorCode(HttpStatus status, String code, String message, String label) {
    this.status = status;
    this.code = code;
    this.message = message;
    this.label = label;
  }
  public String code() {
    return code;
  }

  public HttpStatus status() {
    return status;
  }

  public String message() {
    return message;
  }

  public String label() {
    return label;
  }
}
