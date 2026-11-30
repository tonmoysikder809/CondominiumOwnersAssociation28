package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;

public class Unit implements Serializable {
    private String unitId;
    private String block;
    private String unitNumber;
    private int floor;
    private double size;
    private double baseFee;
    private String status;
    private double unpaidBalance;

    public Unit(String unitId, String block, String unitNumber, int floor, double size, double baseFee, String status, double unpaidBalance) {
        this.unitId = unitId;
        this.block = block;
        this.unitNumber = unitNumber;
        this.floor = floor;
        this.size = size;
        this.baseFee = baseFee;
        this.status = status;
        this.unpaidBalance = unpaidBalance;
    }

    public String getUnitId() {
        return unitId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        this.baseFee = baseFee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getUnpaidBalance() {
        return unpaidBalance;
    }

    public void setUnpaidBalance(double unpaidBalance) {
        this.unpaidBalance = unpaidBalance;
    }

    @Override
    public String toString() {
        return "Unit{" +
                "unitId='" + unitId + "'" +
                ", block='" + block + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", floor=" + floor +
                ", size=" + size +
                ", baseFee=" + baseFee +
                ", status='" + status + "'" +
                ", unpaidBalance=" + unpaidBalance +
                '}';
    }
}
