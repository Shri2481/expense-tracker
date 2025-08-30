package com.append.expense_tracker.users.controller;

import com.append.expense_tracker.user_balance.dto.UserMonthBalanceCreditedDTO;
import com.append.expense_tracker.user_transactions.dto.UserTransactionDTO;
import com.append.expense_tracker.user_transactions.service.UserTransactionService;
import com.append.expense_tracker.users.dtos.UserDto;
import com.append.expense_tracker.users.entity.UserEntity;
import com.append.expense_tracker.users.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

	@Autowired
    private  UserService userService;
	
	@Autowired
    private  UserTransactionService service;

    @PostMapping("/create-user")
    public String createUser(@ModelAttribute UserDto userDTO, Model model) {
        UserDto createdUser = userService.createUser(userDTO);
        model.addAttribute("user", createdUser);
        return "registration-success"; // Show a success page or redirect
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long userId) {
        return userService.getUserById(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable("id") Long userId, @RequestBody UserDto userDTO) {
        try {
            UserDto updatedUser = userService.updateUser(userId, userDTO);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model, HttpServletRequest req) {

        HttpSession session = req.getSession();
        UserEntity user = userService.checkCredentials(username, password);
        
        Map<String , String> userBalance = getUserBalance(user.getUserId());
        
        String userAvailableBalance = "0.00";
        
        if(userAvailableBalance!=null) {
        	userAvailableBalance = service.getUserAvailableBalance(user.getUserId());
        }
       
        if (user!=null) {
        	Long userId = user.getUserId();
        	String userName = user.getUsername();
            model.addAttribute("username", userName);
            model.addAttribute("creditedBalance", userBalance.get("creditedBalance"));
            model.addAttribute("userAvailableBalance", userAvailableBalance);
            model.addAttribute("month", userBalance.get("month"));
            model.addAttribute("year", userBalance.get("year"));
           
            model.addAttribute("userMonthBalanceCreditedDTO", new UserMonthBalanceCreditedDTO());
            model.addAttribute("userTransactionDTO", new UserTransactionDTO());
            session.setAttribute("userId",userId);
            return "dashboard";
        } else {
            return "404";
        }
        
        
    }
    
    public Map<String ,String> getUserBalance(Long userId){
    	Map<String ,String> map = userService.getUserBalance(userId);
    	
    	return map;
    }


}
