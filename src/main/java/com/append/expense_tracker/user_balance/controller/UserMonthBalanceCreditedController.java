package com.append.expense_tracker.user_balance.controller;
import com.append.expense_tracker.user_balance.dto.UserMonthBalanceCreditedDTO;
import com.append.expense_tracker.user_balance.service.UserMonthBalanceCreditedService;
import com.append.expense_tracker.utils.controller.Utils;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api/balance")
public class UserMonthBalanceCreditedController {

    @Autowired
    private UserMonthBalanceCreditedService service;
    
    @Autowired
    private Utils utils;


    
    @PostMapping
    public String save(@ModelAttribute UserMonthBalanceCreditedDTO dto,
                       HttpServletRequest req,
                       RedirectAttributes redirectAttributes) {
        Long userId = utils.getUserId(req);
        dto.setUserId(userId);
        service.save(dto);

        redirectAttributes.addFlashAttribute("successMessage", "Balance saved successfully!");
        return "dashboard";
    }


    @GetMapping("/{id}")
    public Optional<UserMonthBalanceCreditedDTO> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping
    public List<UserMonthBalanceCreditedDTO> findAll() {
        return service.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
}
