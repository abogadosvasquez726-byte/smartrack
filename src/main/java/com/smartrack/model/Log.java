package com.smartrack.smarttrack.model;

import java.time.LocalDateTime;

/**
 * Represents a Log entry created by a technician.
 * Stores project and activity details.
 */
public class Log {
    private int logId;
    private int techId;
    private String projectName;
    private String logContent;
    private LocalDateTime logTimestamp;
    private String siteName;

    // Getters and setters
    public int getLogId() { return logId; }
    public void setLogId(int logId) { this.logId = logId; }

    public int getTechId() { return techId; }
    public void setTechId(int techId) { this.techId = techId; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getLogContent() { return logContent; }
    public void setLogContent(String logContent) { this.logContent = logContent; }

    public LocalDateTime getLogTimestamp() { return logTimestamp; }
    public void setLogTimestamp(LocalDateTime logTimestamp) { this.logTimestamp = logTimestamp; }

    public String getSiteName() { return siteName; }
    public void setSiteName(String siteName) { this.siteName = siteName; }
}

