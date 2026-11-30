package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class OwnershipTransfer implements Serializable {
    private String applicationId;
    private String unitId;
    private String unitNumber;
    private String sellerOwnerId;
    private String sellerName;
    private String buyerName;
    private String buyerPhone;
    private String buyerNid;
    private LocalDate transferDate;
    private String status;
    private String rejectionReason;
    private LocalDate decisionDate;

    public OwnershipTransfer(String applicationId, String unitId, String unitNumber, String sellerOwnerId, String sellerName, String buyerName, String buyerPhone, String buyerNid, LocalDate transferDate, String status, String rejectionReason, LocalDate decisionDate) {
        this.applicationId = applicationId;
        this.unitId = unitId;
        this.unitNumber = unitNumber;
        this.sellerOwnerId = sellerOwnerId;
        this.sellerName = sellerName;
        this.buyerName = buyerName;
        this.buyerPhone = buyerPhone;
        this.buyerNid = buyerNid;
        this.transferDate = transferDate;
        this.status = status;
        this.rejectionReason = rejectionReason;
        this.decisionDate = decisionDate;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getUnitId() {
        return unitId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getSellerOwnerId() {
        return sellerOwnerId;
    }

    public void setSellerOwnerId(String sellerOwnerId) {
        this.sellerOwnerId = sellerOwnerId;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getBuyerPhone() {
        return buyerPhone;
    }

    public void setBuyerPhone(String buyerPhone) {
        this.buyerPhone = buyerPhone;
    }

    public String getBuyerNid() {
        return buyerNid;
    }

    public void setBuyerNid(String buyerNid) {
        this.buyerNid = buyerNid;
    }

    public LocalDate getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(LocalDate transferDate) {
        this.transferDate = transferDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public LocalDate getDecisionDate() {
        return decisionDate;
    }

    public void setDecisionDate(LocalDate decisionDate) {
        this.decisionDate = decisionDate;
    }

    @Override
    public String toString() {
        return "OwnershipTransfer{" +
                "applicationId='" + applicationId + "'" +
                ", unitId='" + unitId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", sellerOwnerId='" + sellerOwnerId + "'" +
                ", sellerName='" + sellerName + "'" +
                ", buyerName='" + buyerName + "'" +
                ", buyerPhone='" + buyerPhone + "'" +
                ", buyerNid='" + buyerNid + "'" +
                ", transferDate=" + transferDate +
                ", status='" + status + "'" +
                ", rejectionReason='" + rejectionReason + "'" +
                ", decisionDate=" + decisionDate +
                '}';
    }
}
