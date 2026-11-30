package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class SecurityIncident implements Serializable {
    private String incidentId;
    private String location;
    private String description;
    private LocalDate incidentDate;
    private String status;

    public SecurityIncident(String incidentId, String location, String description, LocalDate incidentDate, String status) {
        this.incidentId = incidentId;
        this.location = location;
        this.description = description;
        this.incidentDate = incidentDate;
        this.status = status;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getIncidentDate() {
        return incidentDate;
    }

    public void setIncidentDate(LocalDate incidentDate) {
        this.incidentDate = incidentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "SecurityIncident{" +
                "incidentId='" + incidentId + "'" +
                ", location='" + location + "'" +
                ", description='" + description + "'" +
                ", incidentDate=" + incidentDate +
                ", status='" + status + "'" +
                '}';
    }
}
