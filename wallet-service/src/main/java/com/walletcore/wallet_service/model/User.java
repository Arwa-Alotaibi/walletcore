package com.walletcore.wallet_service.model;

import com.walletcore.wallet_service.enums.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Setter
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotNull(message = "National ID is required")
    @Min(value = 1000000000L, message = "Invalid national ID")
    @Max(value = 9999999999L, message = "Invalid national ID")
    @Column(unique = true, nullable = false)
    private Long nationalId ;

    @NotBlank(message = "Full name is required")
    @Column(nullable = false)
    private String fullName;

    @NotBlank(message = "Password is required")
    @Column(nullable = false)
    private String password;


    @Email
    @Column(unique = true, nullable = false)
    @NotBlank(message = "the email should not null !")
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus userStatus;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
