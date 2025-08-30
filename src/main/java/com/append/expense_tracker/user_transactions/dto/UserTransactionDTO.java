package com.append.expense_tracker.user_transactions.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserTransactionDTO {
	private Long tranId;
    private Long userId;
    private Integer expenseLookupDet;
    private BigDecimal expensedAmount;
    private BigDecimal availableBalance;
    private Integer statusLookupDet;
    private String creditedBalanceStr;
    private String userAvailableBalanceStr;
    private String lookupDetTransactionCode;
    
    private BigDecimal creditedBalance;
    
	public Long getTranId() {
		return tranId;
	}
	public void setTranId(Long tranId) {
		this.tranId = tranId;
	}
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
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
	public BigDecimal getCreditedBalance() {
		return creditedBalance;
	}
	public void setCreditedBalance(BigDecimal creditedBalance) {
		this.creditedBalance = creditedBalance;
	}
	public String getCreditedBalanceStr() {
		return creditedBalanceStr;
	}
	public void setCreditedBalanceStr(String creditedBalanceStr) {
		this.creditedBalanceStr = creditedBalanceStr;
	}
	public String getUserAvailableBalanceStr() {
		return userAvailableBalanceStr;
	}
	public void setUserAvailableBalanceStr(String userAvailableBalanceStr) {
		this.userAvailableBalanceStr = userAvailableBalanceStr;
	}
	public String getLookupDetTransactionCode() {
		return lookupDetTransactionCode;
	}
	public void setLookupDetTransactionCode(String lookupDetTransactionCode) {
		this.lookupDetTransactionCode = lookupDetTransactionCode;
	}
    
	
    
    
}
