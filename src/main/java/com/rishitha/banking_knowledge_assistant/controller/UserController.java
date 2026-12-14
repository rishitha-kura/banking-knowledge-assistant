package com.rishitha.banking_knowledge_assistant.controller;
import com.rishitha.banking_knowledge_assistant.model.User;
import com.rishitha.banking_knowledge_assistant.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/users")
public class UserController {
@Autowired
    private UserService userService;
// Register User
    @PostMapping("/register")
    @ResponseBody
    public User registerUser(@RequestBody User user) {
        return userService.createAccount(user);
    }
// Login User
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {
User user = userService.login(email, password);
if (user != null) {
            model.addAttribute("user", user);
            return "dashboard";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
    }
// Deposit Money
    @PostMapping("/deposit")
    @ResponseBody
    public User deposit(@RequestParam String accountNumber,
                        @RequestParam Double amount) {
return userService.deposit(accountNumber, amount);
    }
// Withdraw Money
    @PostMapping("/withdraw")
    @ResponseBody
    public User withdraw(@RequestParam String accountNumber,
                         @RequestParam Double amount) {
return userService.withdraw(accountNumber, amount);
    }
    @GetMapping("/balance")
@ResponseBody
public User getBalance(@RequestParam String accountNumber) {
    return userService.getUserByAccountNumber(accountNumber);
}
@PostMapping("/transfer")
@ResponseBody
public String transferMoney(@RequestParam String fromAccount,
                            @RequestParam String toAccount,
                            @RequestParam Double amount) {

    return userService.transferMoney(fromAccount, toAccount, amount);
}
}