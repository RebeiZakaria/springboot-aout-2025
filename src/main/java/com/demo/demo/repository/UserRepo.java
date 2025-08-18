package com.demo.demo.repository;

import com.demo.demo.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<UserEntity,Long> {
    /* NAMED METHOD */
    boolean existsByUsername(String username);
    UserEntity findByUsername(String username);
    List<UserEntity> findByUsernameAndEmailStartingWith(String username, String email);
    UserEntity findByEmail(String email);

    /* JPQL METHOD */
    @Query("SELECT u FROM UserEntity u WHERE u.username=?1 ")
    UserEntity findUserByUsernameJPQL(String username);
    @Query("SELECT CASE WHEN COUNT(u)>0 THEN true ELSE false end from UserEntity u WHERE u.username=:username")
    boolean existsByUsernamejpqlboolean(@Param("username") String username);

    /* SQL METHOD */
    @Query(value = "SELECT * FROM users u WHERE u.username=?1",nativeQuery = true)
    List<UserEntity> findByUsernameNativeQuery(String username) ;
    @Query(value = "SELECT count(*) FROM users WHERE username=:u",nativeQuery = true)
    List<UserEntity> existsByUsernamesqlboolean(@Param("u") String username) ;
    @Query(value = "select * from users WHERE username like :cle%", nativeQuery = true)
    List<UserEntity> findBycle(@Param("cle") String cle) ;
    @Query(value = "select * from users WHERE email like %:domain%", nativeQuery = true)
    List<UserEntity> findBydomaine(@Param("domain") String un) ;

}
