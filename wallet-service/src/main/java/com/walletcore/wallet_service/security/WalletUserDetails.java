package com.walletcore.wallet_service.security;

import com.walletcore.wallet_service.enums.UserStatus;
import com.walletcore.wallet_service.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.Collections;

public class WalletUserDetails implements UserDetails {

    private final User user;

    public WalletUserDetails(User user) {
        this.user = user;
    }

    @Override
    public String getUsername() {
        return user.getEmail();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }


    @Override
    public boolean isEnabled() {
        return UserStatus.ACTIVE.equals(user.getUserStatus());
    }
}