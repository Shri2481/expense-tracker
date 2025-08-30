package com.append.expense_tracker.user_transactions.service;


import java.util.List;
import java.util.Map;

import com.append.expense_tracker.user_transactions.dto.UserTransactionDTO;

public interface UserTransactionService {
    UserTransactionDTO create(UserTransactionDTO dto);
    UserTransactionDTO update(UserTransactionDTO dto);
    UserTransactionDTO getById(Long id);
    List<UserTransactionDTO> getAll();
    void delete(Long id);
    String getUserAvailableBalance(Long userId);
    List<Map<String,String>> getUserWiseTransaction(Long userId);
}
