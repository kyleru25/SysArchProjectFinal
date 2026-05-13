package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.Model.LoginRequest;
import com.example.demo.Model.LoginResult;
import com.example.demo.Service.LoginPageService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginPageController {

    @Autowired
    private LoginPageService loginPageService;

   @GetMapping("/")
    public String loginSystec(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "LoginPage";
    }

    @PostMapping("/")
    public String loginSystec(@ModelAttribute LoginRequest loginRequest,
                              HttpSession session,
                              Model model) {
        try {
            LoginResult result = loginPageService.login(loginRequest.getUsername(), loginRequest.getPassword());

            if (result.getRole().equals("STUDENT")) {
                session.setAttribute("loggedInStudent", result.getUser());
                return "redirect:/mainPage";
            }

            if (result.getRole().equals("ADMIN")) {
                session.setAttribute("loggedInAdmin", result.getUser());
                return "redirect:/adminMainPage";
            }

            if (result.getRole().equals("CI")) {
                session.setAttribute("loggedInCI", result.getUser());
                return "redirect:/ciMainPage";
            }

            model.addAttribute("error", "Unknown user role.");
            return "LoginPage";

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "LoginPage";
        }
    }
}