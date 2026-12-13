package com.sachin.userservice.repo;

import com.sachin.userservice.entity.UserEntity;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo  extends JpaRepository<UserEntity,Long> {


         boolean existsByEmail(String email);



          boolean existsByEmailAndIdNot(String email,long id);

         boolean existsById(long id);
}
