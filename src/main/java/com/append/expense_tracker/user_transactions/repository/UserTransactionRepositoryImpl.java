package com.append.expense_tracker.user_transactions.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import com.append.expense_tracker.user_transactions.entity.UserTransaction;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class UserTransactionRepositoryImpl implements UserTransactionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public UserTransaction save(UserTransaction transaction) {
        if (transaction.getTranId() == null) {
            entityManager.persist(transaction);
            return transaction;
        } else {
            return entityManager.merge(transaction);
        }
    }

    @Override
    public Optional<UserTransaction> findById(Long id) {
        return Optional.ofNullable(entityManager.find(UserTransaction.class, id));
    }

    @Override
    public List<UserTransaction> findAll() {
        return entityManager.createQuery("SELECT t FROM UserTransaction t", UserTransaction.class)
                .getResultList();
    }

    @Override
    public void deleteById(Long id) {
        findById(id).ifPresent(entityManager::remove);
    }

    @Override
    public Boolean checkItsUserFirstTransaction(Long userId) {
        String jpql = "SELECT COUNT(ut) FROM UserTransaction ut WHERE ut.userId = :userId";
        
        Long count = (Long) entityManager
            .createQuery(jpql, Long.class)
            .setParameter("userId", userId)
            .getSingleResult();

        return count == 0;
    }

    @Override
    public BigDecimal getUserAvailableBalance(Long userId) {
        String jpql = "select ut.availableBalance from UserTransaction ut where ut.userId = :userId order by ut.id desc";

        return entityManager.createQuery(jpql, BigDecimal.class)
                            .setParameter("userId", userId)
                            .setMaxResults(1)
                            .getSingleResult();
    }

    @Override
    public List<Object[]> getUserWiseTransaction(Long userId) {
        String jpql = "SELECT " +
                "ut.tranId, " +
                "u.username, " +
                "umbc.balance AS credited_balance, " +
                "ut.expensedAmount AS expense_amount, " +
                "ld2.lookupDetDesc AS transaction_status, " +
                "ut.availableBalance AS available_balance, " +
                "ld.lookupDetDesc AS expenses_for " +
                "FROM UserTransaction ut " +
                "LEFT JOIN UserEntity u ON u.userId = ut.userId " +
                "LEFT JOIN UserMonthBalanceCredited umbc ON umbc.userId = ut.userId " +
                "LEFT JOIN LookupDet ld ON ld.id = ut.expenseLookupDet AND ld.status = 'Y' " +
                "LEFT JOIN LookupDet ld2 ON ld2.id = ut.statusLookupDet AND ld2.status = 'Y' " +
                "WHERE u.userId = :userId";

        return entityManager.createQuery(jpql)
                            .setParameter("userId", userId)
                            .getResultList();
    }

    @Override
    public Boolean checkUserIsUserFirstTransaction(Long userId) {
        String jpql = "SELECT COUNT(ut) FROM UserTransaction ut WHERE ut.userId = :userId";
        Long count = entityManager.createQuery(jpql, Long.class)
                                  .setParameter("userId", userId)
                                  .getSingleResult();
        return count == 0;
    }


}
