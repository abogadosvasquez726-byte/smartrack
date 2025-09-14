package com.smartrack.smarttrack.Controller;

import com.smartrack.smarttrack.dao.ManagerDAO;
import com.smartrack.smarttrack.dao.TechDAO;
import com.smartrack.smarttrack.model.Manager;
import com.smartrack.smarttrack.model.Tech;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

/**
 * Controller responsible for handling user login requests.
 * <p>
 * This controller manages authentication for both Managers and Technicians.
 * It validates user credentials using DAO classes and sets the user role
 * in the HTTP session. Depending on the user type, it redirects to the
 * appropriate landing page.
 * </p>
 * <p>
 * Spring MVC annotations:
 * <ul>
 *   <li>@Controller – Marks this class as a Spring MVC controller.</li>
 *   <li>@PostMapping("/login") – Maps POST requests for the login form submission.</li>
 * </ul>
 * </p>
 */
@Controller
public class LoginServlet {

    private final ManagerDAO managerDAO = new ManagerDAO();
    private final TechDAO techDAO = new TechDAO();

    // Mostrar la página de login
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // devuelve login.jsp
    }

    // Procesar login
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        // Validar login de Manager
        Manager manager = managerDAO.validateLogin(email, password);
        if (manager != null) {
            session.setAttribute("userRole", "manager");
            session.setAttribute("user", manager);
            return "landing";
        }

        // Validar login de Technician
        Tech tech = techDAO.validateLogin(email, password);
        if (tech != null) {
            session.setAttribute("userRole", "tech");
            session.setAttribute("user", tech);
            return "landing";
        }

        // Login inválido
        model.addAttribute("errorMessage", "Invalid email or password.");
        return "login";
    }
}
