package org.example.studentcrudweb.controller;

import org.example.studentcrudweb.dto.UserDTO;
import org.example.studentcrudweb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute UserDTO userDTO, Model model) {
        if (userService.existsByUsername(userDTO.getUsername())) {
            model.addAttribute("error", "이미 사용 중인 아이디입니다.");
            return "register";
        }

        userService.register(userDTO);
        return "redirect:/login";
    }
}
