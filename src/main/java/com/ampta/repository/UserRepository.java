package com.ampta.repository;

import com.ampta.entity.RoleType;
import com.ampta.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole_Name(RoleType roleType);

    Optional<User> findByUserIdAndRole_Name(String id, RoleType roleType);

    List<User> findAllByUserIdInAndRole_Name(List<String> ids, RoleType roleType);

    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.active = :active WHERE u.userId = :userId")
    int updateActiveStatus(@Param("userId") String userId, @Param("active") boolean active);
}
