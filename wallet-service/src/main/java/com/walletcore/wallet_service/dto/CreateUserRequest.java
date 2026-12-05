package com.walletcore.wallet_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateUserRequest {

    @NotNull(message = "the national id should not null")
    @Min(value = 1000000000L, message = "Invalid national ID")
    @Max(value = 9999999999L, message = "Invalid national ID")
    private Long nationalId ;

    @NotBlank(message = "the full name should not null ")
    private String fullName;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64)
    private String password;

    @Email
    @NotBlank(message = "the email should not null")
    private String email;

}
