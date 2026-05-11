package com.example.tuwaiqexercise18.Repository;

import com.example.tuwaiqexercise18.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {


    User findUserById(Integer id);
    List<User> findUsersByRole(String role);
    User findUserByEmail(String email);
    boolean existsByUsername(String username);

    @Query("select u from User u where u.id=?1")
    User getUserById(Integer id);

    @Query("select u from User u where u.age>=?1")
    List<User> getUsersByAgeOrAbove(Integer age);

    @Query("select u from User u where u.role=?1")
    List<User> getUsersByRole(String role);

    @Query("select u from User u where u.username = ?1 and u.password = ?2")
    User login(String username, String password);

    boolean existsByEmail(String email);
}
