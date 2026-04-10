package com.example.userservice.service;
/*
import com.example.userservice.dto.UserRegistrationRequest;
import com.example.userservice.dto.UserResponse;
import com.example.userservice.entity.User;
import com.example.userservice.exception.DataNotFoundException;
import com.example.userservice.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService{

    @Autowired
    private IUserRepository userRepository;


    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {

          //COPYING DATA FROM DTO TO ENTITY
        User userEntity=new User();
        userEntity.setName(request.getName());
        userEntity.setEmail(request.getEmail());
        userEntity.setPhone(request.getPhone());

        User user=userRepository.save(userEntity);//return the user type of entity


        //Converting the entity data(response from the database ) to dto
        UserResponse userResponse=new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setName(user.getName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        User user=IUserRepository.save(userEntity);


        return userResponse;
    }

    @Override
    public UserResponse getUserById(Long userId) {

        Optional<User> optionalUser=userRepository.findById(userId);

        if(optionalUser.isPresent()){
            User user=optionalUser.get();
          return  mapToResponse()
            UserResponse userResponse=mapToResponse(user);

            return UserResponse(user);
        }
        else{
            throw new DataNotFoundException("user not found with id:"+userId);
        }


    }

    private UserResponse mapToResponse(User user){

        UserResponse response=new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());


    }
}
*/



import com.example.userservice.dto.UserRegistrationRequest;
import com.example.userservice.dto.UserResponse;
import com.example.userservice.entity.User;
import com.example.userservice.exception.DataNotFoundException;
import com.example.userservice.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private IUserRepository userRepository;

    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {

        // COPYING DATA FROM DTO TO ENTITY
        User userEntity = new User();
        userEntity.setName(request.getName());
        userEntity.setEmail(request.getEmail());
        userEntity.setPhone(request.getPhone());

        // save entity
        User user = userRepository.save(userEntity);

        // convert entity → DTO
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setName(user.getName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());

        return userResponse;
    }

    @Override
    public UserResponse getUserById(Long userId) {

        Optional<User> optionalUser = userRepository.findById(userId);

        if (optionalUser.isPresent()) {

            User user = optionalUser.get();

            UserResponse userResponse = mapToResponse(user);

            return userResponse;
        }
        else {
            throw new DataNotFoundException("user not found with id:" + userId);
        }
    }

    private UserResponse mapToResponse(User user) {

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());

        return response;
    }
}