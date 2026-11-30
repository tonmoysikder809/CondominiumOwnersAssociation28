package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class AmenityBooking implements Serializable {
    private String bookingId;
    private String amenityId;
    private String amenityName;
    private String ownerId;
    private String unitNumber;
    private LocalDate bookingDate;
    private String timeSlot;
    private int guests;
    private String status;

    public AmenityBooking(String bookingId, String amenityId, String amenityName, String ownerId, String unitNumber, LocalDate bookingDate, String timeSlot, int guests, String status) {
        this.bookingId = bookingId;
        this.amenityId = amenityId;
        this.amenityName = amenityName;
        this.ownerId = ownerId;
        this.unitNumber = unitNumber;
        this.bookingDate = bookingDate;
        this.timeSlot = timeSlot;
        this.guests = guests;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getAmenityId() {
        return amenityId;
    }

    public void setAmenityId(String amenityId) {
        this.amenityId = amenityId;
    }

    public String getAmenityName() {
        return amenityName;
    }

    public void setAmenityName(String amenityName) {
        this.amenityName = amenityName;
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

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public int getGuests() {
        return guests;
    }

    public void setGuests(int guests) {
        this.guests = guests;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "AmenityBooking{" +
                "bookingId='" + bookingId + "'" +
                ", amenityId='" + amenityId + "'" +
                ", amenityName='" + amenityName + "'" +
                ", ownerId='" + ownerId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", bookingDate=" + bookingDate +
                ", timeSlot='" + timeSlot + "'" +
                ", guests=" + guests +
                ", status='" + status + "'" +
                '}';
    }
}
