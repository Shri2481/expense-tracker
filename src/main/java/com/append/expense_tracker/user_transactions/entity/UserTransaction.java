package com.append.expense_tracker.user_transactions.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

import com.append.expense_tracker.users.entity.UserEntity;
import com.append.expense_tracker.utils.entity.LookupDet;

@Entity
@Table(name = "user_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tran_id")
    private Long tranId;

    @Column(name = "user_id", nullable = false)
    private Integer userId ;

    
    @Column(name = "expense_lookupdet_id", nullable = false)
    private Integer expenseLookupDet;

    @Column(name = "expensed_amount", nullable = false)
    private BigDecimal expensedAmount;

    @Column(name = "available_balance", nullable = false)
    private BigDecimal availableBalance;

   
    @Column(name = "status_lookupdet_id", nullable = false)
    private Integer statusLookupDet;


	public Long getTranId() {
		return tranId;
	}


	public void setTranId(Long tranId) {
		this.tranId = tranId;
	}


	public Integer getUserId() {
		return userId;
	}


	public void setUserId(Integer userId) {
		this.userId = userId;
	}


	public Integer getExpenseLookupDet() {
		return expenseLookupDet;
	}


	public void setExpenseLookupDet(Integer expenseLookupDet) {
		this.expenseLookupDet = expenseLookupDet;
	}


	public BigDecimal getExpensedAmount() {
		return expensedAmount;
	}


	public void setExpensedAmount(BigDecimal expensedAmount) {
		this.expensedAmount = expensedAmount;
	}


	public BigDecimal getAvailableBalance() {
		return availableBalance;
	}


	public void setAvailableBalance(BigDecimal availableBalance) {
		this.availableBalance = availableBalance;
	}


	public Integer getStatusLookupDet() {
		return statusLookupDet;
	}


	public void setStatusLookupDet(Integer statusLookupDet) {
		this.statusLookupDet = statusLookupDet;
	}

	
    
    
    
}
