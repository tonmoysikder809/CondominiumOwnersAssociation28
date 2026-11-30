package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class VisitorPreApproval implements Serializable {
    private String passCode;
    private String ownerId;
    private String unitNumber;
    private String visitorName;
    private String phone;
    private LocalDate visitDate;
    private String purpose;
    private String status;

    public VisitorPreApproval(String passCode, String ownerId, String unitNumber, String visitorName, String phone, LocalDate visitDate, String purpose, String status) {
        this.passCode = passCode;
        this.ownerId = ownerId;
        this.unitNumber = unitNumber;
        this.visitorName = visitorName;
        this.phone = phone;
        this.visitDate = visitDate;
        this.purpose = purpose;
        this.status = status;
    }

    public String getPassCode() {
        return passCode;
    }

    public void setPassCode(String passCode) {
        this.passCode = passCode;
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

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "VisitorPreApproval{" +
                "passCode='" + passCode + "'" +
                ", ownerId='" + ownerId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", visitorName='" + visitorName + "'" +
                ", phone='" + phone + "'" +
                ", visitDate=" + visitDate +
                ", purpose='" + purpose + "'" +
                ", status='" + status + "'" +
                '}';
    }
}
