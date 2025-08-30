package com.append.expense_tracker.utils.controller;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.append.expense_tracker.utils.service.UtilService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class Utils {

    @Autowired
    private  UtilService service;
    @GetMapping("/lookupDet-list-using-code")
    public List<Map<String,String>> getLookUpList(@RequestParam String lookupCode){
        List<Map<String,String>> list = service.getLookUpList(lookupCode);
        return list;

    }
    
    public Long getUserId(HttpServletRequest req) {
    	HttpSession session = req.getSession();
    	
    	Long id = (Long)session.getAttribute("userId");   
    	
    	return id;
    }
    
    public static String formatAmountInINR(BigDecimal amount) {
        Locale indiaLocale = new Locale("en", "IN");
        NumberFormat formatter = NumberFormat.getCurrencyInstance(indiaLocale);
        return formatter.format(amount);
    }
    
    
    public  BigDecimal convertToBigDecimal(String currencyString) {
        if (currencyString == null || currencyString.isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be null or empty");
        }

        // Remove currency symbol and commas
        String cleaned = currencyString.replace("₹", "").replace(",", "").trim();

        try {
            return new BigDecimal(cleaned);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid currency format: " + currencyString, e);
        }
    }

}
