package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;

public class Owner implements Serializable {
    private String ownerId;
    private String unitId;
    private String unitNumber;
    private String name;
    private String nid;
    private String phone;
    private String email;
    private String status;

    public Owner(String ownerId, String unitId, String unitNumber, String name, String nid, String phone, String email, String status) {
        this.ownerId = ownerId;
        this.unitId = unitId;
        this.unitNumber = unitNumber;
        this.name = name;
        this.nid = nid;
        this.phone = phone;
        this.email = email;
        this.status = status;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getUnitId() {
        return unitId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNid() {
        return nid;
    }

    public void setNid(String nid) {
        this.nid = nid;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Owner{" +
                "ownerId='" + ownerId + "'" +
                ", unitId='" + unitId + "'" +
                ", unitNumber='" + unitNumber + "'" +
                ", name='" + name + "'" +
                ", nid='" + nid + "'" +
                ", phone='" + phone + "'" +
                ", email='" + email + "'" +
                ", status='" + status + "'" +
                '}';
    }
}
