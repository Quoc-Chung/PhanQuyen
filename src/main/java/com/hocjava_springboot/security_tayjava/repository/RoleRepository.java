package com.hocjava_springboot.security_tayjava.repository;

import com.hocjava_springboot.security_tayjava.entity.Role;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository  extends JpaRepository<Role, Long> {
  @Query("SELECT r FROM Role r "
         + "JOIN UserHasRole ur ON ur.role = r "
         + "WHERE ur.user.id = :userId")
  List<Role> getAllByUserId(@Param("userId") Long userId);

  @Query("SELECT r FROM Role r WHERE r.name = :roleName")
  Optional<Role> findRoleByName(@Param("roleName") String roleName);
}
