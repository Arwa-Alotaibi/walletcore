package com.walletcore.wallet_service.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.walletcore.wallet_service.dto.TransactionSearchRequest;
import com.walletcore.wallet_service.exception.HandleArgumentException;
import com.walletcore.wallet_service.model.QTransaction;
import com.walletcore.wallet_service.model.Transaction;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Repository
public class TransactionRepositoryImpl implements TransactionRepositoryCustom{
    private final JPAQueryFactory queryFactory;

    public TransactionRepositoryImpl(JPAQueryFactory queryFactory){
        this.queryFactory = queryFactory;
    }

    private BooleanBuilder buildWhere(TransactionSearchRequest searchRequest , Long walletId){
        QTransaction transaction = QTransaction.transaction;
        BooleanBuilder where = new BooleanBuilder();
        if (walletId == null || walletId <= 0){
            throw new HandleArgumentException("invalid wallet id");
        }
        where.and(transaction.senderWallet.walletId.eq(walletId)
                .or(transaction.receiverWallet.walletId.eq(walletId)));

        if (searchRequest.getStatus() != null) {
            where.and(transaction.transactionStatus
                    .eq(searchRequest.getStatus()));
        }

        if (searchRequest.getTransactionType() != null) {
            where.and(transaction.transactionType
                    .eq(searchRequest.getTransactionType()));
        }
        return where;
    }


    @Override
    public Page<Transaction> searchTransactions(TransactionSearchRequest transactionSearchRequest, Long walletId) {
        QTransaction transaction = QTransaction.transaction;
        TransactionSearchRequest request =
                transactionSearchRequest != null
                        ? transactionSearchRequest
                        : new TransactionSearchRequest();

        BooleanBuilder where = buildWhere(request,walletId);

        int page = request.getPage() != null
                ? request.getPage() : 0;

        int size = request.getSize() != null
                ? request.getSize() : 10;

        Pageable pageable =  PageRequest.of(page, size);
        List<Transaction> transactions =  queryFactory.selectFrom(transaction)
                .where(where)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(
                        transaction.createdAt.desc(),
                        transaction.transactionId.desc()
                )
                .fetch();


        Long totalElements = queryFactory.select(transaction.count())
                .from(transaction)
                .where(where)
                .fetchOne();

        return new PageImpl<>(
                transactions,
                pageable,
                totalElements != null ? totalElements : 0L
        );
        

    }
}
