package com.smartrack.smarttrack.model;

import com.smartrack.smarttrack.model.Manager;
import java.sql.*;

	/**
	 * Represents a Technician entity in the system.
	 * Each technician is associated with a manager.
	 */
	public class Tech {
	    private int techId;
	    private String techFirstName;
	    private String techLastName;
	    private String techPassword;
	    private String techEmail;
	    private int managerId;

	    // Getters and setters
	    public int getTechId() { return techId; }
	    public void setTechId(int techId) { this.techId = techId; }

	    public String getTechFirstName() { return techFirstName; }
	    public void setTechFirstName(String techFirstName) { this.techFirstName = techFirstName; }

	    public String getTechLastName() { return techLastName; }
	    public void setTechLastName(String techLastName) { this.techLastName = techLastName; }

	    public String getTechPassword() { return techPassword; }
	    public void setTechPassword(String techPassword) { this.techPassword = techPassword; }

	    public String getTechEmail() { return techEmail; }
	    public void setTechEmail(String techEmail) { this.techEmail = techEmail; }

	    public int getManagerId() { return managerId; }
	    public void setManagerId(int managerId) { this.managerId = managerId; }
	}


