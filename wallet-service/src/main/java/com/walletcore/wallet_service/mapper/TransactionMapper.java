package com.walletcore.wallet_service.mapper;


import com.walletcore.wallet_service.dto.WalletTransactionResponse;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.model.Transaction;
import com.walletcore.wallet_service.model.Wallet;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    private final ModelMapper mapper;

    public TransactionMapper(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public WalletTransactionResponse mapToResponse(Transaction transaction){
        WalletTransactionResponse walletTransactionResponse = mapper.map(transaction, WalletTransactionResponse.class);
        Wallet wallet = getWallet(transaction);
        walletTransactionResponse.setWalletId(wallet.getWalletId());
        walletTransactionResponse.setBalanceAfter(wallet.getBalance());
        walletTransactionResponse.setWalletStatus(wallet.getWalletStatus());
        return walletTransactionResponse;
    }

    private Wallet getWallet(Transaction transaction) {
        return switch (transaction.getTransactionType()) {
            case TOP_UP ->
                 transaction.getReceiverWallet();

            case WITHDRAWAL ->
                 transaction.getSenderWallet();

            case TRANSFER -> throw new IllegalStateException(
                    "Transfer is not supported yet");
        };
    }

}
