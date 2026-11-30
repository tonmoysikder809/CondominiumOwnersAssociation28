package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class AmenityClosure implements Serializable {
    private String amenityId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;

    public AmenityClosure(String amenityId, LocalDate startDate, LocalDate endDate, String reason) {
        this.amenityId = amenityId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
    }
}
