package com.walletcore.wallet_service.controller;

import com.walletcore.wallet_service.dto.CreateUserRequest;
import com.walletcore.wallet_service.dto.CreateUserResponse;
import com.walletcore.wallet_service.dto.UpdateUserRequest;
import com.walletcore.wallet_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService= userService;
    }

    @PostMapping
    public ResponseEntity<CreateUserResponse> addUser(@Valid @RequestBody CreateUserRequest createUserRequest){
        CreateUserResponse createUserResponse = userService.addUser(createUserRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createUserResponse);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CreateUserResponse> getUserDetails(@PathVariable Long userId){
        CreateUserResponse createUserResponse = userService.getUserDetails(userId);
        return ResponseEntity.ok(createUserResponse);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<CreateUserResponse> updateUser(@PathVariable Long userId, @Valid @RequestBody UpdateUserRequest updateUserRequest){
        CreateUserResponse createUserResponse = userService.updateUser(updateUserRequest,userId);
        return ResponseEntity.ok(createUserResponse);
    }

    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<String> deactivate(@PathVariable Long userId){
        userService.deactivateUser(userId);
        return ResponseEntity.ok("User deactivated successfully");
    }


}
