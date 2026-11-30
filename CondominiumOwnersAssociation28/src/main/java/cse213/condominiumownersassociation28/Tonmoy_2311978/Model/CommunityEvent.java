package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class CommunityEvent implements Serializable {
    private String amenityId;
    private String title;
    private LocalDate eventDate;
    private String timeSlot;
    private String description;
    private String status;

    public CommunityEvent(String amenityId, String title, LocalDate eventDate, String timeSlot, String description, String status) {
        this.amenityId = amenityId;
        this.title = title;
        this.eventDate = eventDate;
        this.timeSlot = timeSlot;
        this.description = description;
        this.status = status;
    }
}
