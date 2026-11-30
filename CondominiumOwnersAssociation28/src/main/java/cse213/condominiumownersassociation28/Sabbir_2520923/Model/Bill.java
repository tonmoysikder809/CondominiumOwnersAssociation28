package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class Bill implements Serializable {
    private String billId;
    private String unitId;
    private String unitNumber;
    private String billingMonth;
    private double totalAmount;
    private LocalDate dueDate;
    private String status;

    public Bill(String billId, String unitId, String unitNumber, String billingMonth, double totalAmount, LocalDate dueDate, String status) {
        this.billId = billId;
        this.unitId = unitId;
        this.unitNumber = unitNumber;
        this.billingMonth = billingMonth;
        this.totalAmount = totalAmount;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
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

    public String getBillingMonth() {
        return billingMonth;
    }

    public void setBillingMonth(String billingMonth) {
        this.billingMonth = billingMonth;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId='" + billId + "'" +
                ", unitId='" + unitId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", billingMonth='" + billingMonth + "'" +
                ", totalAmount=" + totalAmount +
                ", dueDate=" + dueDate +
                ", status='" + status + "'" +
                '}';
    }
}
