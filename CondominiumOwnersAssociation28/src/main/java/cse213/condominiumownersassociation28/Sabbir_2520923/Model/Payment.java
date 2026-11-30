package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class Payment implements Serializable {
    private String paymentId;
    private String billId;
    private String ownerId;
    private String unitNumber;
    private double amount;
    private String paymentMethod;
    private String transactionId;
    private LocalDate paymentDate;
    private String status;
    private LocalDate verificationDate;

    public Payment(String paymentId, String billId, String ownerId, String unitNumber, double amount, String paymentMethod, String transactionId, LocalDate paymentDate, String status, LocalDate verificationDate) {
        this.paymentId = paymentId;
        this.billId = billId;
        this.ownerId = ownerId;
        this.unitNumber = unitNumber;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;
        this.paymentDate = paymentDate;
        this.status = status;
        this.verificationDate = verificationDate;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getVerificationDate() {
        return verificationDate;
    }

    public void setVerificationDate(LocalDate verificationDate) {
        this.verificationDate = verificationDate;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + "'" +
                ", billId='" + billId + "'" +
                ", ownerId='" + ownerId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", amount=" + amount +
                ", paymentMethod='" + paymentMethod + "'" +
                ", transactionId='" + transactionId + "'" +
                ", paymentDate=" + paymentDate +
                ", status='" + status + "'" +
                ", verificationDate=" + verificationDate +
                '}';
    }
}
