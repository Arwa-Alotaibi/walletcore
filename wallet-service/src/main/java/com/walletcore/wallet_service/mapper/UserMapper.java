package com.walletcore.wallet_service.mapper;

import com.walletcore.wallet_service.dto.CreateUserRequest;
import com.walletcore.wallet_service.dto.CreateUserResponse;
import com.walletcore.wallet_service.model.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    private final ModelMapper mapper;

    public UserMapper(ModelMapper mapper){
        this.mapper = mapper;
    }

    public CreateUserResponse mapToResponse(User user){
        return mapper.map(user,CreateUserResponse.class);
    }

    public User mapToEntity(CreateUserRequest createUserRequest){
        return User.builder()
                 .nationalId(createUserRequest.getNationalId())
                 .fullName(createUserRequest.getFullName())
                 .email(createUserRequest.getEmail())
                 .build();
    }

}
