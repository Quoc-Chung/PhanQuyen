INSERT INTO tbl_user (
    created_at, created_by, updated_at, updated_by,
    date_of_birth, email, first_name, gender,
    last_name, password, phone, status, type, username
) VALUES
      (NOW(), 'system', NOW(), 'system',
       '1995-05-10', 'alice@example.com', 'Alice', 'FEMALE',
       'Nguyen', 'password123', '0901111222', 'ACTIVE', 'USER', 'alice'),

      (NOW(), 'system', NOW(), 'system',
       '1990-08-20', 'bob@example.com', 'Bob', 'MALE',
       'Tran', 'password123', '0902222333', 'INACTIVE', 'ADMIN', 'bob'),

      (NOW(), 'system', NOW(), 'system',
       '2000-01-15', 'charlie@example.com', 'Charlie', 'OTHER',
       'Pham', 'password123', '0903333444', 'ACTIVE', 'OWNER', 'charlie'),

      (NOW(), 'system', NOW(), 'system',
       '1998-12-01', 'daisy@example.com', 'Daisy', 'FEMALE',
       'Le', 'password123', '0904444555', 'NONE', 'USER', 'daisy'),

      (NOW(), 'system', NOW(), 'system',
       '1992-03-25', 'edward@example.com', 'Edward', 'MALE',
       'Hoang', 'password123', '0905555666', 'ACTIVE', 'ADMIN', 'edward');

INSERT INTO tbl_address (
    created_at, created_by, updated_at, updated_by,
    apartment_number, floor, building, street_number, street,
    city, country, user_id, address_type
) VALUES
      (NOW(), 'system', NOW(), 'system',
       '101', '1', 'A', '12', 'Nguyen Trai',
       'Ha Noi', 'Vietnam', 1, 1),

      (NOW(), 'system', NOW(), 'system',
       '202', '2', 'B', '45', 'Le Loi',
       'Ho Chi Minh City', 'Vietnam', 2, 1),

      (NOW(), 'system', NOW(), 'system',
       '303', '3', 'C', '78', 'Tran Hung Dao',
       'Da Nang', 'Vietnam', 3, 2),

      (NOW(), 'system', NOW(), 'system',
       '404', '4', 'D', '90', 'Pham Van Dong',
       'Hai Phong', 'Vietnam', 4, 2),

      (NOW(), 'system', NOW(), 'system',
       '505', '5', 'E', '123', 'Nguyen Hue',
       'Can Tho', 'Vietnam', 5, 3);


INSERT INTO tbl_role (
    id, created_at, created_by, updated_at, updated_by, name, description
) VALUES
      (1, NOW(), 'system', NOW(), 'system', 'sysadmin', 'Super administrator, full access'),
      (2, NOW(), 'system', NOW(), 'system', 'admin', 'Administrator, manage system'),
      (3, NOW(), 'system', NOW(), 'system', 'manager', 'Manager role, manage users and resources'),
      (4, NOW(), 'system', NOW(), 'system', 'user', 'Normal user with basic permissions');

INSERT INTO tbl_permission (
    id, created_at, created_by, updated_at, updated_by, name, description
) VALUES
      (1, NOW(), 'system', NOW(), 'system', 'Full Access', 'Có toàn quyền trong hệ thống'),
      (2, NOW(), 'system', NOW(), 'system', 'View', 'Quyền xem dữ liệu'),
      (3, NOW(), 'system', NOW(), 'system', 'Add', 'Quyền thêm dữ liệu'),
      (4, NOW(), 'system', NOW(), 'system', 'Update', 'Quyền cập nhật dữ liệu'),
      (5, NOW(), 'system', NOW(), 'system', 'Delete', 'Quyền xoá dữ liệu'),
      (6, NOW(), 'system', NOW(), 'system', 'Upload', 'Quyền upload dữ liệu/tập tin'),
      (7, NOW(), 'system', NOW(), 'system', 'Import', 'Quyền import dữ liệu từ file'),
      (8, NOW(), 'system', NOW(), 'system', 'Export', 'Quyền export dữ liệu ra file'),
      (9, NOW(), 'system', NOW(), 'system', 'Send', 'Quyền gửi thông tin'),
      (10, NOW(), 'system', NOW(), 'system', 'Share', 'Quyền chia sẻ dữ liệu');


INSERT INTO tbl_group (
    id, created_at, created_by, updated_at, updated_by, name, description, role_id
) VALUES
      (1, NOW(), 'system', NOW(), 'system', 'Group DevOps', 'Nhóm phụ trách DevOps, CI/CD và hạ tầng', 2),
      (2, NOW(), 'system', NOW(), 'system', 'Group Backend', 'Nhóm phát triển API và business logic', 3),
      (3, NOW(), 'system', NOW(), 'system', 'Group Frontend', 'Nhóm phát triển UI/UX và giao diện người dùng', 4);


INSERT INTO tbl_user_has_role (
    created_at, created_by, updated_at, updated_by, user_id, role_id
) VALUES
      (NOW(), 'system', NOW(), 'system', 1, 4), -- Alice -> user
      (NOW(), 'system', NOW(), 'system', 2, 2), -- Bob -> admin
      (NOW(), 'system', NOW(), 'system', 3, 1), -- Charlie -> sysadmin
      (NOW(), 'system', NOW(), 'system', 4, 4), -- Daisy -> user
      (NOW(), 'system', NOW(), 'system', 5, 3); -- Edward -> manager



INSERT INTO tbl_group_has_user (
    created_at, created_by, updated_at, updated_by, group_id, user_id
) VALUES
      (NOW(), 'system', NOW(), 'system', 3, 1), -- Alice -> Frontend
      (NOW(), 'system', NOW(), 'system', 2, 2), -- Bob -> Backend
      (NOW(), 'system', NOW(), 'system', 1, 3), -- Charlie -> DevOps
      (NOW(), 'system', NOW(), 'system', 3, 4), -- Daisy -> Frontend
      (NOW(), 'system', NOW(), 'system', 1, 5); -- Edward -> DevOps


INSERT INTO tbl_role_has_permission (
    created_at, created_by, updated_at, updated_by, role_id, permission_id
) VALUES
      -- sysadmin
      (NOW(), 'system', NOW(), 'system', 1, 1),

      -- admin
      (NOW(), 'system', NOW(), 'system', 2, 2),
      (NOW(), 'system', NOW(), 'system', 2, 3),
      (NOW(), 'system', NOW(), 'system', 2, 4),
      (NOW(), 'system', NOW(), 'system', 2, 5),

      -- manager
      (NOW(), 'system', NOW(), 'system', 3, 2),
      (NOW(), 'system', NOW(), 'system', 3, 3),
      (NOW(), 'system', NOW(), 'system', 3, 4),

      -- user
      (NOW(), 'system', NOW(), 'system', 4, 2);
