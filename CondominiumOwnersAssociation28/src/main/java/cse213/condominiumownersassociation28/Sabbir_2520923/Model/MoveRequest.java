package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class MoveRequest implements Serializable {
    private String moveRequestId;
    private String ownerId;
    private String unitNumber;
    private String moveType;
    private LocalDate preferredDate;
    private String timeSlot;
    private String status;

    public MoveRequest(String moveRequestId, String ownerId, String unitNumber, String moveType, LocalDate preferredDate, String timeSlot, String status) {
        this.moveRequestId = moveRequestId;
        this.ownerId = ownerId;
        this.unitNumber = unitNumber;
        this.moveType = moveType;
        this.preferredDate = preferredDate;
        this.timeSlot = timeSlot;
        this.status = status;
    }

    public String getMoveRequestId() {
        return moveRequestId;
    }

    public void setMoveRequestId(String moveRequestId) {
        this.moveRequestId = moveRequestId;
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

    public String getMoveType() {
        return moveType;
    }

    public void setMoveType(String moveType) {
        this.moveType = moveType;
    }

    public LocalDate getPreferredDate() {
        return preferredDate;
    }

    public void setPreferredDate(LocalDate preferredDate) {
        this.preferredDate = preferredDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MoveRequest{" +
                "moveRequestId='" + moveRequestId + "'" +
                ", ownerId='" + ownerId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", moveType='" + moveType + "'" +
                ", preferredDate=" + preferredDate +
                ", timeSlot='" + timeSlot + "'" +
                ", status='" + status + "'" +
                '}';
    }
}
