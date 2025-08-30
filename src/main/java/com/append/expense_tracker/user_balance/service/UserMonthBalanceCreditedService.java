package com.append.expense_tracker.user_balance.service;


import com.append.expense_tracker.user_balance.dto.UserMonthBalanceCreditedDTO;

import java.util.List;
import java.util.Optional;

public interface UserMonthBalanceCreditedService {
    UserMonthBalanceCreditedDTO save(UserMonthBalanceCreditedDTO dto);
    Optional<UserMonthBalanceCreditedDTO> findById(Long id);
    List<UserMonthBalanceCreditedDTO> findAll();
    void deleteById(Long id);
}
