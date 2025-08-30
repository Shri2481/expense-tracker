package com.append.expense_tracker.user_balance.repository;


import com.append.expense_tracker.user_balance.entity.UserMonthBalanceCredited;

import java.util.List;
import java.util.Optional;

public interface UserMonthBalanceCreditedRepository {
    UserMonthBalanceCredited save(UserMonthBalanceCredited entity);
    Optional<UserMonthBalanceCredited> findById(Long id);
    List<UserMonthBalanceCredited> findAll();
    void deleteById(Long id);
}

