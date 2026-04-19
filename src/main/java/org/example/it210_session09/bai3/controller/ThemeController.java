package org.example.it210_session09.bai3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {

        Cookie themeCookie = new Cookie("theme_mode", theme);

        themeCookie.setMaxAge(30 * 24 * 60 * 60);

        themeCookie.setHttpOnly(true);

        themeCookie.setPath("/");

        response.addCookie(themeCookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String viewHomePage(
            @CookieValue(value = "theme_mode", defaultValue = "light") String currentTheme,
            Model model) {

        model.addAttribute("currentTheme", currentTheme);

        return "home-page";
    }
}