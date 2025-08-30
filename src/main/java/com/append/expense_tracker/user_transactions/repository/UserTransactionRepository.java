package com.append.expense_tracker.user_transactions.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.append.expense_tracker.user_transactions.entity.UserTransaction;

public interface UserTransactionRepository {
	  UserTransaction save(UserTransaction transaction);
	    Optional<UserTransaction> findById(Long id);
	    List<UserTransaction> findAll();
	    void deleteById(Long id);
	    Boolean checkItsUserFirstTransaction(Long userId);
	    BigDecimal getUserAvailableBalance(Long userId);
		List<Object[]> getUserWiseTransaction(Long userId);
		Boolean checkUserIsUserFirstTransaction(Long userId);
}
