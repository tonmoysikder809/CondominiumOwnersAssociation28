package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;


public class Amenity implements Serializable {
    private String amenityId;
    private String name;
    private int capacity;
    private String openingHours;
    private String availableSlots;
    private String status;

    public Amenity(String amenityId, String name, int capacity, String openingHours, String availableSlots, String status) {
        this.amenityId = amenityId;
        this.name = name;
        this.capacity = capacity;
        this.openingHours = openingHours;
        this.availableSlots = availableSlots;
        this.status = status;
    }

    public String getAmenityId() {
        return amenityId;
    }

    public void setAmenityId(String amenityId) {
        this.amenityId = amenityId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getOpeningHours() {
        return openingHours;
    }

    public void setOpeningHours(String openingHours) {
        this.openingHours = openingHours;
    }

    public String getAvailableSlots() {
        return availableSlots;
    }

    public void setAvailableSlots(String availableSlots) {
        this.availableSlots = availableSlots;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Amenity{" +
                "amenityId='" + amenityId + "'" +
                ", name='" + name + "'" +
                ", capacity=" + capacity +
                ", openingHours='" + openingHours + "'" +
                ", availableSlots='" + availableSlots + "'" +
                ", status='" + status + "'" +
                '}';
    }
}
