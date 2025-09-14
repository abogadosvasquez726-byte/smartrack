package com.smartrack.smarttrack.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller responsible for handling requests related to the landing page.
 * 
 * <p>
 * This controller maps the URL <code>/landing</code> to the landing.jsp view.
 * The landing page serves as the main dashboard where Managers and Technicians
 * can navigate to their respective functionalities.
 * </p>
 * 
 * Example usage:
 * <ul>
 *   <li>Manager: Add User, Search User, Search Logs</li>
 *   <li>Technician: Create Log, View Log History</li>
 * </ul>
 * 
 * The JSP file is located under <code>/WEB-INF/views/landing.jsp</code>.
 * 
 * @author Ruben
 * @version 1.0
 */
@Controller
public class LandingServlet {

    /**
     * Handles GET requests to <code>/landing</code>.
     * 
     * @return the logical view name for the landing page (<code>landing.jsp</code>)
     */
    @GetMapping("/landing")
    public String showLanding() {
        return "landing"; // resolved by Spring to /WEB-INF/views/landing.jsp
    }
}
