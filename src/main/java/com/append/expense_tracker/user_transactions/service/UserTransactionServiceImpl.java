package com.append.expense_tracker.user_transactions.service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.append.expense_tracker.user_transactions.dto.UserTransactionDTO;
import com.append.expense_tracker.user_transactions.entity.UserTransaction;
import com.append.expense_tracker.user_transactions.repository.UserTransactionRepository;
import com.append.expense_tracker.utils.controller.CommonCode;
import com.append.expense_tracker.utils.controller.Utils;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserTransactionServiceImpl implements UserTransactionService {

	@Autowired
	UserTransactionRepository repository;

	@Autowired
	Utils utils;

	ModelMapper mapper = new ModelMapper();

	@Override
	public UserTransactionDTO create(UserTransactionDTO dto) {
		Boolean isUserFirstTransaction = repository.checkItsUserFirstTransaction(dto.getUserId());
		BigDecimal availableBalance;

		if (isUserFirstTransaction) {
			BigDecimal baseBalance = dto.getCreditedBalance();
			BigDecimal expensedAmount = dto.getExpensedAmount();
			if (dto.getLookupDetTransactionCode().equals(CommonCode.CREDITED)) {
				availableBalance = baseBalance.add(expensedAmount);
			} else {
				availableBalance = baseBalance.subtract(expensedAmount);
			}
		} else {
			BigDecimal baseBalance = utils.convertToBigDecimal(dto.getUserAvailableBalanceStr());
			BigDecimal expensedAmount = dto.getExpensedAmount();
			if (dto.getLookupDetTransactionCode().equals(CommonCode.CREDITED)) {
				availableBalance = baseBalance.add(expensedAmount);
			} else {
				availableBalance = baseBalance.subtract(expensedAmount);
			}
		}

		dto.setAvailableBalance(availableBalance);

		UserTransaction entity = mapToEntity(dto);
		UserTransaction savedEntity = repository.save(entity);
		return mapToDTO(savedEntity);
	}

	@Override
	public UserTransactionDTO update(UserTransactionDTO dto) {
		if (dto.getTranId() == null)
			throw new IllegalArgumentException("tranId must not be null for update");

		UserTransaction entity = mapToEntity(dto);
		return mapToDTO(repository.save(entity));
	}

	@Override
	public UserTransactionDTO getById(Long id) {
		return repository.findById(id).map(this::mapToDTO)
				.orElseThrow(() -> new EntityNotFoundException("UserTransaction not found with id: " + id));
	}

	@Override
	public List<UserTransactionDTO> getAll() {
		return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	@Override
	public void delete(Long id) {
		repository.deleteById(id);
	}

	private UserTransactionDTO mapToDTO(UserTransaction entity) {
		return mapper.map(entity, UserTransactionDTO.class);
	}

	private UserTransaction mapToEntity(UserTransactionDTO dto) {
		return mapper.map(dto, UserTransaction.class);

	}

	@Override
	public String getUserAvailableBalance(Long userId) {
	    Boolean isUserFirstTransaction = repository.checkUserIsUserFirstTransaction(userId);

	    BigDecimal availableBalance;

	    if (Boolean.TRUE.equals(isUserFirstTransaction)) {
	        availableBalance = BigDecimal.ZERO;
	    } else {
	        availableBalance = repository.getUserAvailableBalance(userId);
	        if (availableBalance == null) {
	            availableBalance = BigDecimal.ZERO;
	        }
	    }

	    return utils.formatAmountInINR(availableBalance);
	}


	@Override
	public List<Map<String, String>> getUserWiseTransaction(Long userId) {
	    List<Object[]> userTransactionObj = repository.getUserWiseTransaction(userId);

	    String[] keys = { 
	        "tranId", 
	        "username", 
	        "creditedBalance", 
	        "expenseAmount", 
	        "transactionStatus",
	        "availableBalance", 
	        "expenses_for" 
	    };

	    return userTransactionObj.stream()
	        .map(obj -> {
	            Map<String, String> map = new LinkedHashMap<>();
	            for (int i = 0; i < keys.length; i++) {
	                map.put(keys[i], obj[i] != null ? obj[i].toString() : "");
	            }
	            return map;
	        })
	        .collect(Collectors.toList());
	}

}
