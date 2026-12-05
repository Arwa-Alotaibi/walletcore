package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.CreateUserRequest;
import com.walletcore.wallet_service.dto.CreateUserResponse;
import com.walletcore.wallet_service.dto.UpdateUserRequest;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    CreateUserResponse addUser(CreateUserRequest createUserRequest);
    CreateUserResponse updateUser(UpdateUserRequest updateUserRequest, Long userId);
    void deactivateUser(Long userid);
    CreateUserResponse getUserDetails(Long userId);
}
