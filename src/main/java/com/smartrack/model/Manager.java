package com.smartrack.smarttrack.model;

	/**
	 * Represents a Manager entity in the system.
	 * Maps to the Manager table in the database.
	 */
	public class Manager {
	    private int managerId;
	    private String managerFirstName;
	    private String managerLastName;
	    private String managerPassword;
	    private String managerEmail;

	    // Getters and setters
	    public int getManagerId() { return managerId; }
	    public void setManagerId(int managerId) { this.managerId = managerId; }

	    public String getManagerFirstName() { return managerFirstName; }
	    public void setManagerFirstName(String managerFirstName) { this.managerFirstName = managerFirstName; }

	    public String getManagerLastName() { return managerLastName; }
	    public void setManagerLastName(String managerLastName) { this.managerLastName = managerLastName; }

	    public String getManagerPassword() { return managerPassword; }
	    public void setManagerPassword(String managerPassword) { this.managerPassword = managerPassword; }

	    public String getManagerEmail() { return managerEmail; }
	    public void setManagerEmail(String managerEmail) { this.managerEmail = managerEmail; }
	}


