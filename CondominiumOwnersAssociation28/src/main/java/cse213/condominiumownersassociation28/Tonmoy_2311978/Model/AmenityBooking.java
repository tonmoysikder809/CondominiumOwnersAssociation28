package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import cse213.condominiumownersassociation28.Shared.DecisionReviewable;

import java.io.Serializable;
import java.time.LocalDate;

public class AmenityBooking implements Serializable, DecisionReviewable {
    private String bookingId;
    private String amenityId;
    private String unitId;
    private String ownerId;
    private LocalDate bookingDate;
    private String timeSlot;
    private int guests;
    private String decisionReason;
    private String decidedBy;
    private LocalDate decisionDate;
    private String status;

    public AmenityBooking(String bookingId, String amenityId, String unitId, String ownerId, LocalDate bookingDate, String timeSlot, int guests, String decisionReason, String decidedBy, LocalDate decisionDate, String status) {
        this.bookingId = bookingId;
        this.amenityId = amenityId;
        this.unitId = unitId;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
        this.timeSlot = timeSlot;
        this.guests = guests;
        this.decisionReason = decisionReason;
        this.decidedBy = decidedBy;
        this.decisionDate = decisionDate;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getAmenityId() {
        return amenityId;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public int getGuests() {
        return guests;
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
        this.decisionReason = reason;
        this.decidedBy = decidedBy;
        this.decisionDate = date;
    }

    public void cancel(String reason) {
        this.status = "Cancelled";
        this.decisionReason = reason;
    }

    public void markCompleted() {
        this.status = "Completed";
    }
}
