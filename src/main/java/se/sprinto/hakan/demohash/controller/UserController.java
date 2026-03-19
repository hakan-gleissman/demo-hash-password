package se.sprinto.hakan.demohash.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import se.sprinto.hakan.demohash.model.LoginForm;
import se.sprinto.hakan.demohash.service.UserService;

@Controller
@RequestMapping("/login")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "form";
    }

    @PostMapping
    public String login(@ModelAttribute LoginForm loginForm, Model model) {
        boolean success = userService.loginUser(loginForm.getUsername(),
                loginForm.getPassword());
        if (success) {
            model.addAttribute("message", "Inloggad!");
        } else {
            model.addAttribute("message", "Misslyckad inloggning");
        }
        model.addAttribute("loginForm", new LoginForm());
        return "form";
    }
}
