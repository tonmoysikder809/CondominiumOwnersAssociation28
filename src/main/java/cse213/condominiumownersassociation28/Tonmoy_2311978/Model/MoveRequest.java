package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import cse213.condominiumownersassociation28.Shared.DecisionReviewable;

import java.io.Serializable;
import java.time.LocalDate;

public class MoveRequest implements Serializable, DecisionReviewable {
    private String moveRequestId;
    private String unitId;
    private String ownerId;
    private String moveType;
    private LocalDate preferredDate;
    private String timeSlot;
    private String rejectionReason;
    private String decidedBy;
    private LocalDate decisionDate;
    private String status;

    public MoveRequest(String moveRequestId, String unitId, String ownerId, String moveType, LocalDate preferredDate, String timeSlot, String rejectionReason, String decidedBy, LocalDate decisionDate, String status) {
        this.moveRequestId = moveRequestId;
        this.unitId = unitId;
        this.ownerId = ownerId;
        this.moveType = moveType;
        this.preferredDate = preferredDate;
        this.timeSlot = timeSlot;
        this.rejectionReason = rejectionReason;
        this.decidedBy = decidedBy;
        this.decisionDate = decisionDate;
        this.status = status;
    }

    public String getMoveRequestId() {
        return moveRequestId;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getMoveType() {
        return moveType;
    }

    public LocalDate getPreferredDate() {
        return preferredDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public void approve(String decidedBy, LocalDate date) {
        this.status = "Approved";
        this.decidedBy = decidedBy;
        this.decisionDate = date;
    }

    @Override
    public void reject(String reason, String decidedBy, LocalDate date) {
        this.status = "Rejected";
        this.rejectionReason = reason;
        this.decidedBy = decidedBy;
        this.decisionDate = date;
    }
}
