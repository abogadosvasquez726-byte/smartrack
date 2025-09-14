package com.smartrack.smarttrack.Controller;

import com.smartrack.smarttrack.dao.ManagerDAO;
import com.smartrack.smarttrack.dao.TechDAO;
import com.smartrack.smarttrack.model.Manager;
import com.smartrack.smarttrack.model.Tech;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller responsible for handling user registration.
 * 
 * Supports registration for both Managers and Technicians.
 * Uses ManagerDAO and TechDAO for database operations.
 */
@Controller
public class RegistrationServlet {

    private final ManagerDAO managerDAO = new ManagerDAO();
    private final TechDAO techDAO = new TechDAO();

    // Show registration form
    @GetMapping("/registration")
    public String showRegistrationForm() {
        return "registration"; // /WEB-INF/views/registration.jsp
    }

    // Handle form submission

    @PostMapping("/registerUser")
    public String registerUser(@RequestParam String firstName,
                               @RequestParam String lastName,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String role,
                               HttpSession session,
                               Model model) {

        // Validate that all fields are filled
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty() || role.isEmpty()) {
            model.addAttribute("errorMessage", "All fields are required.");
            return "registration";
        }

        try {
            if ("manager".equalsIgnoreCase(role)) {
                // Create a new manager
                Manager manager = new Manager();
                manager.setManagerFirstName(firstName);
                manager.setManagerLastName(lastName);
                manager.setManagerEmail(email);
                manager.setManagerPassword(password);

                boolean created = managerDAO.insertManager(manager);
                if (created) {
                    model.addAttribute("successMessage", "Manager registered successfully!");
                } else {
                    model.addAttribute("errorMessage", "Email already exists or database error.");
                }

            } else if ("tech".equalsIgnoreCase(role)) {
                // Only allow managers to create technicians
                Manager currentManager = (Manager) session.getAttribute("user");
                if (currentManager == null) {
                    model.addAttribute("errorMessage", "Only managers can register technicians.");
                    return "registration";
                }

                Tech tech = new Tech();
                tech.setTechFirstName(firstName);
                tech.setTechLastName(lastName);
                tech.setTechEmail(email);
                tech.setTechPassword(password);
                tech.setManagerId(currentManager.getManagerId()); // Assign the manager ID

                boolean created = techDAO.insertTech(tech);
                if (created) {
                    model.addAttribute("successMessage", "Technician registered successfully!");
                } else {
                    model.addAttribute("errorMessage", "Email already exists or database error.");
                }

            } else {
                model.addAttribute("errorMessage", "Invalid role selected.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("errorMessage", "Unexpected error occurred.");
        }

        return "registration";
    }

}
