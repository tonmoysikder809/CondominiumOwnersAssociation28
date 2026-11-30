package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class EntryLog implements Serializable {
    private String entryId;
    private String personName;
    private String contactNo;
    private String entryType;
    private String unitId;
    private String workOrderId;
    private String workerId;
    private String purpose;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private String status;
    private LocalDateTime refusedTime;

    public EntryLog(String entryId, String personName, String contactNo, String entryType, String unitId, String workOrderId, String workerId, String purpose, LocalDateTime checkInTime, LocalDateTime checkOutTime, String status, LocalDateTime refusedTime) {
        this.entryId = entryId;
        this.personName = personName;
        this.contactNo = contactNo;
        this.entryType = entryType;
        this.unitId = unitId;
        this.workOrderId = workOrderId;
        this.workerId = workerId;
        this.purpose = purpose;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.status = status;
        this.refusedTime = refusedTime;
    }

    public String getEntryId() {
        return entryId;
    }

    public String getPersonName() {
        return personName;
    }

    public String getEntryType() {
        return entryType;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getRefusedTime() {
        return refusedTime;
    }

    public void recordExit(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
        this.status = "Checked Out";
    }

    public boolean isStillInside() {
        return status.equals("Inside");
    }

    public String getUnitIdOrWorkOrder() {
        if (entryType.equals("Vendor Worker")) {
            return workOrderId;
        }
        return unitId;
    }
}
