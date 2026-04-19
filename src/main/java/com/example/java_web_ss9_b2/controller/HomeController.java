package com.example.demo.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model
    ) {
        model.addAttribute("msg", "Chào mừng " + guestName + "!");
        return "home-page";
    }

    // giả lập sau khi user mua hàng → lưu cookie
    @GetMapping("/set-name")
    public String setName(HttpServletResponse response) {
        Cookie cookie = new Cookie("guest_name", "Dung");
        cookie.setMaxAge(7 * 24 * 60 * 60);
        cookie.setPath("/");

        response.addCookie(cookie);

        return "redirect:/home";
    }
}