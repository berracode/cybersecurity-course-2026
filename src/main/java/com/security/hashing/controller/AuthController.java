package com.security.hashing.controller;

import com.security.hashing.UserDto;
import com.security.hashing.entity.UserEntity;
import com.security.hashing.repository.UserRepository;
import com.security.hashing.service.TurnstileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequiredArgsConstructor
@Controller
public class AuthController {

    private final TurnstileService turnstileService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

//    @PostMapping("/login")
//    public String processLogin(@RequestParam("cf-turnstile-response") String captchaToken) {
//        if (turnstileService.isTokenValid(captchaToken)) {
//            return "redirect:/";
//        } else {
//            return "redirect:/login?error=captcha";
//        }
//    }


    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("usuario", new UserDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute UserDto user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(UserEntity.builder().username(user.getUsername()).password(user.getPassword()).build());

        return "redirect:/login?registered";
    }

}

