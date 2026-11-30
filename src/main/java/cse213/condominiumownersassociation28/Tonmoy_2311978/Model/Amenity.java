package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.ArrayList;

public class Amenity implements Serializable {
    private String amenityId, name, status;
    private  int capacity;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private ArrayList<String> availableSlots;

    public Amenity(String amenityId, String name, String status, int capacity, LocalTime openingTime, LocalTime closingTime, ArrayList<String> availableSlots) {
        this.amenityId = amenityId;
        this.name = name;
        this.status = status;
        this.capacity = capacity;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.availableSlots = availableSlots;
    }

    public String getAmenityId() {
        return amenityId;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public int getCapacity() {
        return capacity;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }
}
