package org.example.studentcrudweb.controller;

import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/student_crud_web_war/", "/home"})
    public String home(HttpSession session) {
        if (session.getAttribute("LOGIN_USER") == null) {
            return "redirect:/login";
        }
        return "home";
    }

}
