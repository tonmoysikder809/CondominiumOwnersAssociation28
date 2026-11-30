package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;

public class Vehicle implements Serializable {
    private String vehicleId;
    private String ownerId;
    private String unitNumber;
    private String registrationNumber;
    private String make;
    private String model;
    private String vehicleType;
    private String status;

    public Vehicle(String vehicleId, String ownerId, String unitNumber, String registrationNumber, String make, String model, String vehicleType, String status) {
        this.vehicleId = vehicleId;
        this.ownerId = ownerId;
        this.unitNumber = unitNumber;
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.vehicleType = vehicleType;
        this.status = status;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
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

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId='" + vehicleId + "'" +
                ", ownerId='" + ownerId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", registrationNumber='" + registrationNumber + "'" +
                ", make='" + make + "'" +
                ", model='" + model + "'" +
                ", vehicleType='" + vehicleType + "'" +
                ", status='" + status + "'" +
                '}';
    }
}
