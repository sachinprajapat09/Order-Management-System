package com.sachin.userservice.service;
import com.sachin.userservice.dto.UserRequest;
import com.sachin.userservice.dto.UserResponse;
import com.sachin.userservice.entity.UserEntity;
import com.sachin.userservice.exception.DuplicatEmailException;
import com.sachin.userservice.exception.UserNotFoundException;
import com.sachin.userservice.repo.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional(readOnly = true)
@AllArgsConstructor
public class UserService {

    private final UserRepo userRepo;


    //  Create User
    @Transactional
    public UserResponse createUser(UserRequest userRequest){

          String email = normalizeEmail(userRequest.getEmail());

            if(userRepo.existsByEmail(email)){
                throw  new DuplicatEmailException("Email already exists");
            }
            UserEntity user1 = new UserEntity();
            user1.setEmail(email);
            user1.setName(userRequest.getName());
           user1.setNumber(userRequest.getNumber());

            UserEntity saveUser =   userRepo.save(user1);
             return mpByResponse(saveUser);

    }

    //   Find by id
    public UserResponse findById(Long id){
         UserEntity user =  userRepo.findById(id).orElseThrow( ()->new UserNotFoundException("User not found"+ id));
         return mpByResponse(user);

    }
    //   get  All user

    public List<UserResponse> findAll(){
        List<UserEntity> users =  userRepo.findAll();
        return users.stream()
                .map(this::mpByResponse)
                .toList();
    }

    // Update User

    public UserResponse updateUser(Long id, UserRequest userRequest){

          UserEntity user =  userRepo.findById(id).orElseThrow(
                      ()->new UserNotFoundException("User not found"+ id));

          String email = normalizeEmail(userRequest.getEmail());
           if(userRepo.existsByEmailAndIdNot(email , id)){
               throw  new DuplicatEmailException("Email already exists");
           }

          user.setName(userRequest.getName());
          user.setNumber(userRequest.getNumber());
          user.setEmail(email);

          return mpByResponse(userRepo.save(user));
    }

    // Delet
    @Transactional
    public  String deleteUser(Long id) {

           UserEntity user =  userRepo.findById(id).orElseThrow(()->new UserNotFoundException("User not found"+ id));

             userRepo.delete(user);
             return "User "+id+" has been deleted";
    }

      private String normalizeEmail(String email){
        return  email.trim().toLowerCase();
      }

       private UserResponse mpByResponse(UserEntity userEntity){
        return UserResponse.builder()
                .id(userEntity.getId())
                .name(userEntity.getName())
                .number(userEntity.getNumber())
                .email(userEntity.getEmail())
                .build();

       }

}
