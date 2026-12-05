package com.walletcore.wallet_service.repository;

import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    Page<Transaction> findBySenderWallet_WalletId(Long walletId, Pageable pageable);
    Page<Transaction> findByReceiverWallet_WalletId(Long walletId,Pageable pageable);
    Page<Transaction> findByReceiverWallet_WalletIdOrSenderWallet_WalletId(
            Long receiverWalletId,
            Long senderWalletId,
            Pageable pageable);

    @Query("""
    SELECT CASE WHEN COUNT(t) > 0
                THEN true ELSE false END
    FROM Transaction t
    LEFT JOIN t.senderWallet s
    LEFT JOIN t.receiverWallet r
    WHERE (s.walletId = :walletId
           OR r.walletId = :walletId)
    AND t.transactionStatus IN :statuses
    """)
    boolean existsPendingTransactions(
            @Param("walletId") Long walletId,
            @Param("statuses") Collection<TransactionStatus> statuses
    );
}
