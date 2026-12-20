package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.model.User;
import com.walletcore.wallet_service.repository.UserRepository;
import com.walletcore.wallet_service.security.WalletUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String email) {
        User myUser = userRepository.findUserByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Wrong username or password"));

        return new WalletUserDetails(myUser);
    }
}
