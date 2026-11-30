package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;

public class Vehicle implements Serializable {
    private String vehicleId;
    private String unitId;
    private String ownerId;
    private String spaceNumber;
    private String registrationNumber;
    private String make;
    private String model;
    private String vehicleType;
    private String status;

    public Vehicle(String vehicleId, String unitId, String ownerId, String spaceNumber, String registrationNumber, String make, String model, String vehicleType, String status) {
        this.vehicleId = vehicleId;
        this.unitId = unitId;
        this.ownerId = ownerId;
        this.spaceNumber = spaceNumber;
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.vehicleType = vehicleType;
        this.status = status;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getModel() {
        return model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getStatus() {
        return status;
    }

    public void assignParkingSpace(String spaceNumber) {
        this.spaceNumber = spaceNumber;
        this.status = "Assigned";
    }
}
