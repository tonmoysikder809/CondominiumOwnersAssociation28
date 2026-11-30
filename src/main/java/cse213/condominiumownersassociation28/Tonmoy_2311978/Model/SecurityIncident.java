package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class SecurityIncident implements Serializable {
    private String incidentId;
    private LocalDate incidentDate;
    private LocalTime incidentTime;
    private String location;
    private String incidentType;
    private String unitId;
    private String description;
    private String loggedBy;
    private String actionTaken;
    private LocalDate resolvedDate;
    private String resolvedBy;
    private String status;

    public SecurityIncident(String incidentId, LocalDate incidentDate, LocalTime incidentTime, String location, String incidentType, String unitId, String description, String loggedBy, String actionTaken, LocalDate resolvedDate, String resolvedBy, String status) {
        this.incidentId = incidentId;
        this.incidentDate = incidentDate;
        this.incidentTime = incidentTime;
        this.location = location;
        this.incidentType = incidentType;
        this.unitId = unitId;
        this.description = description;
        this.loggedBy = loggedBy;
        this.actionTaken = actionTaken;
        this.resolvedDate = resolvedDate;
        this.resolvedBy = resolvedBy;
        this.status = status;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public LocalDate getIncidentDate() {
        return incidentDate;
    }

    public LocalTime getIncidentTime() {
        return incidentTime;
    }

    public String getLocation() {
        return location;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getStatus() {
        return status;
    }

    public void resolve(String actionTaken, String resolvedBy, LocalDate date) {
        this.actionTaken = actionTaken;
        this.resolvedBy = resolvedBy;
        this.resolvedDate = date;
        this.status = "Closed";
    }

    public void reportRuleViolation(String actionTaken, String resolvedBy, LocalDate date) {
        this.actionTaken = actionTaken;
        this.resolvedBy = resolvedBy;
        this.resolvedDate = date;
        this.status = "Reported";
    }
}
