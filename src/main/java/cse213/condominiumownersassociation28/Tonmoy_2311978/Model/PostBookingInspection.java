package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class PostBookingInspection implements Serializable {
    private String bookingId;
    private String condition;
    private String notes;
    private LocalDate inspectionDate;

    public PostBookingInspection(String bookingId, String condition, String notes, LocalDate inspectionDate) {
        this.bookingId = bookingId;
        this.condition = condition;
        this.notes = notes;
        this.inspectionDate = inspectionDate;
    }
}
