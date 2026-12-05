package com.walletcore.wallet_service.repository;

import com.walletcore.wallet_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findUserByEmail(String email);
    Optional<User> findUserByNationalId(Long nationalId);
    boolean existsByEmail(String email);
    boolean existsByNationalId(Long nationalId);

}
