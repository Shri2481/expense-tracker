package com.append.expense_tracker.user_transactions.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.append.expense_tracker.user_transactions.dto.UserTransactionDTO;
import com.append.expense_tracker.user_transactions.service.UserTransactionService;
import com.append.expense_tracker.utils.controller.Utils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class UserTransactionController {

	@Autowired
    private  UserTransactionService service;
	
	@Autowired
	Utils util;

	@PostMapping("/expense")
	public String createExpense(@RequestBody UserTransactionDTO dto,HttpServletRequest req) {
		BigDecimal creditedBal = util.convertToBigDecimal(dto.getCreditedBalanceStr());
		
		dto.setUserId(util.getUserId(req));
		dto.setCreditedBalance(creditedBal);
		
	    service.create(dto);
	    return "dashboard";
	}


    @PutMapping("/{id}")
    public ResponseEntity<UserTransactionDTO> update(@PathVariable Long id, @RequestBody UserTransactionDTO dto) {
        dto.setTranId(id);
        return ResponseEntity.ok(service.update(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserTransactionDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/user-transaction-list")
    public List<Map<String , String>> getUserWiseTransaction(HttpServletRequest req) {
    	Long userId = util.getUserId(req);
    	
    	List<Map<String , String>> userTrasaction = service.getUserWiseTransaction(userId);
    	
    	return userTrasaction;
        
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }    
}
