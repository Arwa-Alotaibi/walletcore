package com.walletcore.wallet_service.dto;

import com.walletcore.wallet_service.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserResponse {
    private Long userId ;
    private String fullName;
    private String email;
    private UserStatus userStatus;
    private LocalDateTime createdAt;
}
