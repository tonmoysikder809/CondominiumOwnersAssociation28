package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;

public class ParkingSpace implements Serializable {
    private String spaceNumber;
    private String location;
    private String availabilityStatus;

    public ParkingSpace(String spaceNumber, String location, String availabilityStatus) {
        this.spaceNumber = spaceNumber;
        this.location = location;
        this.availabilityStatus = availabilityStatus;
    }

    public String getSpaceNumber() {
        return spaceNumber;
    }

    public String getLocation() {
        return location;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void allocate() {
        this.availabilityStatus = "Occupied";
    }

    public boolean isAvailable() {
        return availabilityStatus.equals("Available");
    }
}
