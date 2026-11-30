package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;

public class Vendor implements Serializable {
    private String vendorId;
    private String companyName;
    private String contactPerson;
    private String phone;
    private String email;
    private String status;

    public Vendor(String vendorId, String companyName, String contactPerson, String phone, String email, String status) {
        this.vendorId = vendorId;
        this.companyName = companyName;
        this.contactPerson = contactPerson;
        this.phone = phone;
        this.email = email;
        this.status = status;
    }

    public String getVendorId() {
        return vendorId;
    }

    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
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
        return "Vendor{" +
                "vendorId='" + vendorId + "'" +
                ", companyName='" + companyName + "'" +
                ", contactPerson='" + contactPerson + "'" +
                ", phone='" + phone + "'" +
                ", email='" + email + "'" +
                ", status='" + status + "'" +
                '}';
    }
}
