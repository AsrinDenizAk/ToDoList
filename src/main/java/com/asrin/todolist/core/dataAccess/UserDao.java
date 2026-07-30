package com.asrin.todolist.core.dataAccess;

import com.asrin.todolist.core.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDao extends JpaRepository<User, Integer> {

    User findByEmail(String email);
    boolean existsByEmail(String email);

}
