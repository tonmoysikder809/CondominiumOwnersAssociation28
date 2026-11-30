package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Parcel implements Serializable {
    private String parcelId;
    private String unitId;
    private String courier;
    private String description;
    private LocalDateTime receivedTimestamp;
    private String collectorName;
    private LocalDateTime collectionTimestamp;
    private String status;

    public Parcel(String parcelId, String unitId, String courier, String description, LocalDateTime receivedTimestamp, String collectorName, LocalDateTime collectionTimestamp, String status) {
        this.parcelId = parcelId;
        this.unitId = unitId;
        this.courier = courier;
        this.description = description;
        this.receivedTimestamp = receivedTimestamp;
        this.collectorName = collectorName;
        this.collectionTimestamp = collectionTimestamp;
        this.status = status;
    }

    public String getParcelId() {
        return parcelId;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getCourier() {
        return courier;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getReceivedTimestamp() {
        return receivedTimestamp;
    }

    public String getStatus() {
        return status;
    }

    public void markCollected(String collectorName, LocalDateTime timestamp) {
        this.collectorName = collectorName;
        this.collectionTimestamp = timestamp;
        this.status = "Collected";
    }
}
