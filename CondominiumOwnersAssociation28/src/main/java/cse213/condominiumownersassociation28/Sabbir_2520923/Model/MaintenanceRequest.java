package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class MaintenanceRequest implements Serializable {
    private String requestId;
    private String ownerId;
    private String unitNumber;
    private String areaType;
    private String category;
    private String urgency;
    private String description;
    private LocalDate requestDate;
    private String source;
    private String status;
    private String reason;
    private LocalDate decisionDate;
    private String decidedBy;

    public MaintenanceRequest(String requestId, String ownerId, String unitNumber, String areaType, String category, String urgency, String description, LocalDate requestDate, String source, String status, String reason, LocalDate decisionDate, String decidedBy) {
        this.requestId = requestId;
        this.ownerId = ownerId;
        this.unitNumber = unitNumber;
        this.areaType = areaType;
        this.category = category;
        this.urgency = urgency;
        this.description = description;
        this.requestDate = requestDate;
        this.source = source;
        this.status = status;
        this.reason = reason;
        this.decisionDate = decisionDate;
        this.decidedBy = decidedBy;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getAreaType() {
        return areaType;
    }

    public void setAreaType(String areaType) {
        this.areaType = areaType;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getUrgency() {
        return urgency;
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDate getDecisionDate() {
        return decisionDate;
    }

    public void setDecisionDate(LocalDate decisionDate) {
        this.decisionDate = decisionDate;
    }

    public String getDecidedBy() {
        return decidedBy;
    }

    public void setDecidedBy(String decidedBy) {
        this.decidedBy = decidedBy;
    }

    @Override
    public String toString() {
        return "MaintenanceRequest{" +
                "requestId='" + requestId + "'" +
                ", ownerId='" + ownerId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", areaType='" + areaType + "'" +
                ", category='" + category + "'" +
                ", urgency='" + urgency + "'" +
                ", description='" + description + "'" +
                ", requestDate=" + requestDate +
                ", source='" + source + "'" +
                ", status='" + status + "'" +
                ", reason='" + reason + "'" +
                ", decisionDate=" + decisionDate +
                ", decidedBy='" + decidedBy + "'" +
                '}';
    }
}
