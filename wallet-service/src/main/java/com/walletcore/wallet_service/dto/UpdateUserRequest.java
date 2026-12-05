package com.walletcore.wallet_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserRequest {

    @NotBlank(message = "the full name should not null ")
    private String fullName;

    @Email
    @NotBlank(message = "the email should not null")
    private String email;
}
