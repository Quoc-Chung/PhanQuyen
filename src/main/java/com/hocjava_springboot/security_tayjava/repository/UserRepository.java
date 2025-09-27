package com.hocjava_springboot.security_tayjava.repository;

import com.hocjava_springboot.security_tayjava.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);

  @Query("SELECT rp.permission.name FROM User u " +
         "INNER JOIN UserHasRole ur ON ur.user.id = u.id " +
         "INNER JOIN RoleHasPermission rp ON rp.role.id = ur.role.id " +
         "WHERE u.id = :id")
  List<String> grantAuthority(@Param("id") Long id);

  @Query("SELECT r.name FROM Role r "
         + "INNER JOIN UserHasRole ur ON r.id = ur.role.id "
         + " WHERE ur.user.id = :userId")
  List<String> findAllRoleByUserId(@Param("userId") Long id);

  boolean existsByUsername(String username);

  boolean existsByEmail(String email);

}
