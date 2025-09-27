package com.hocjava_springboot.security_tayjava.dto.request;
import com.hocjava_springboot.security_tayjava.utils.enums.Gender;
import com.hocjava_springboot.security_tayjava.utils.enums.UserStatus;
import com.hocjava_springboot.security_tayjava.utils.enums.UserType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "DTO dùng để tạo/cập nhật thông tin người dùng")
public class UserRequestDTO {

  @Schema(description = "Tên họ của người dùng", example = "Nguyen")
  private String firstName;

  @Schema(description = "Tên gọi của người dùng", example = "An")
  private String lastName;

  @Schema(description = "Ngày sinh của người dùng", example = "1995-08-20")
  private Date dateOfBirth;

  @Schema(description = "Giới tính của người dùng (MALE/FEMALE/OTHER)", example = "MALE")
  private Gender gender;

  @Schema(description = "Số điện thoại liên hệ", example = "0987654321")
  private String phone;

  @Schema(description = "Địa chỉ email", example = "an.nguyen@example.com")
  private String email;

  @Schema(description = "Tên đăng nhập", example = "annguyen95")
  private String username;

  @Schema(description = "Mật khẩu đăng nhập", example = "12345678")
  private String password;

  @Schema(description = "Loại người dùng (ADMIN/USER/...)", example = "USER")
  private UserType type;

  @Schema(description = "Trạng thái người dùng (ACTIVE/INACTIVE/LOCKED)", example = "ACTIVE")
  private UserStatus status;

  @Schema(description = "Người tạo bản ghi", example = "admin")
  private String createdBy;

  @Schema(description = "Người cập nhật bản ghi gần nhất", example = "system")
  private String updatedBy;

  @Schema(description = "Thời gian tạo bản ghi", example = "2024-08-23T10:00:00")
  private LocalDateTime createdAt;

  @Schema(description = "Thời gian cập nhật bản ghi", example = "2024-08-23T12:00:00")
  private LocalDateTime updatedAt;
}
