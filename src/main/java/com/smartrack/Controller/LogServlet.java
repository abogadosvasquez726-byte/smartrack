package com.smartrack.smarttrack.Controller;

import com.smartrack.smarttrack.dao.LogDAO;
import com.smartrack.smarttrack.model.Log;
import com.smartrack.smarttrack.model.Tech;

import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LogServlet {

    private final LogDAO logDAO = new LogDAO();

    // Mostrar formulario para crear un nuevo log
    @GetMapping("/newLog")
    public String showNewLogForm(HttpSession session, Model model) {
        Tech tech = (Tech) session.getAttribute("user");

        if (tech == null || !"tech".equals(session.getAttribute("userRole"))) {
            return "redirect:/landing"; // redirige si no es técnico
        }

        return "newLog"; // JSP que muestra el formulario
    }

    // Procesar creación del log
    @PostMapping("/createLog")
    public String createLog(HttpSession session,
                            String project_name,
                            String site_name,
                            String log_content,
                            Model model) {
        Tech tech = (Tech) session.getAttribute("user");

        if (tech == null || !"tech".equals(session.getAttribute("userRole"))) {
            model.addAttribute("errorMessage", "You must be logged in as a technician to create logs.");
            return "login";
        }

        try {
            Log log = new Log();
            log.setTechId(tech.getTechId());
            log.setProjectName(project_name);
            log.setSiteName(site_name);
            log.setLogContent(log_content);
            log.setLogTimestamp(LocalDateTime.now());

            boolean inserted = logDAO.insertLog(log);

            if (inserted) {
                model.addAttribute("successMessage", "Log created successfully!");
            } else {
                model.addAttribute("errorMessage", "Error saving log. Try again.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("errorMessage", "Unexpected error: " + e.getMessage());
        }

        return "newLog";
    }
}
