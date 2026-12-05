package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.CreateUserRequest;
import com.walletcore.wallet_service.dto.CreateUserResponse;
import com.walletcore.wallet_service.dto.UpdateUserRequest;
import com.walletcore.wallet_service.enums.UserStatus;
import com.walletcore.wallet_service.exception.ResourceNotFoundException;
import com.walletcore.wallet_service.mapper.UserMapper;
import com.walletcore.wallet_service.model.User;
import com.walletcore.wallet_service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Objects;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final UserValidationService userValidationService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository ,UserValidationService userValidationService
            ,UserMapper userMapper,
            PasswordEncoder passwordEncoder   ){
        this.userRepository = userRepository;
        this.userValidationService = userValidationService;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public CreateUserResponse addUser(CreateUserRequest createUserRequest){
        // validate no duplicate data
        userValidationService.validateUserRegistration(createUserRequest.getEmail(),createUserRequest.getNationalId());
        User user = userMapper.mapToEntity(createUserRequest);
        String hashedPassword = passwordEncoder.encode(
                createUserRequest.getPassword());
        user.setPassword(hashedPassword);
        user.setUserStatus(UserStatus.ACTIVE);
       User savedUser =  userRepository.save(user);
        return userMapper.mapToResponse(savedUser);
    }

    @Override
    public CreateUserResponse getUserDetails(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));
        return userMapper.mapToResponse(user);
    }

    @Override
    @Transactional
    public CreateUserResponse updateUser(UpdateUserRequest updateUserRequest, Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));
        userValidationService.validateUserIsActive(user.getUserStatus());
       if(!Objects.equals(user.getEmail(), updateUserRequest.getEmail())){
           userValidationService.validateEmailAvailability(updateUserRequest.getEmail());
        }
       user.setEmail(updateUserRequest.getEmail());
       user.setFullName(updateUserRequest.getFullName());
       return userMapper.mapToResponse(user);
    }

    @Override
    @Transactional
    public void deactivateUser(Long userId){
        User user = userRepository.findById(userId).orElseThrow(
                ()-> new ResourceNotFoundException("User not found"));

        userValidationService.validateUserDeactivation(user);
        user.setUserStatus(UserStatus.INACTIVE);
    }
}
