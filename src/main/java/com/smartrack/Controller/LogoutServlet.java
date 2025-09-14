package com.smartrack.smarttrack.Controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogoutServlet {

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // destruye la sesión
        return "redirect:/login"; // redirige a login
    }
}
