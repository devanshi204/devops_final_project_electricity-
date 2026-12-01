package com.example.electricity.usage.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.electricity.usage.domain.User;
import com.example.electricity.usage.repository.UserRepository;

import jakarta.servlet.http.HttpSession;
@Controller
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @GetMapping("/logout")
public String logout(jakarta.servlet.http.HttpSession session) {
    session.invalidate();
    return "redirect:/index.html";
}
    @PostMapping("/signup")
    public String signup(User user) {
        userRepository.save(user);
        return "redirect:/login.html";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("userId", user.getId());
            return "redirect:/dashboard.html";
        }

        return "redirect:/login.html";
    }
}
