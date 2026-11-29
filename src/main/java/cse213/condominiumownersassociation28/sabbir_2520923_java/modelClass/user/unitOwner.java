package cse213.condominiumownersassociation28.sabbir_2520923_java.modelClass.user;

import cse213.condominiumownersassociation28.Shared.User;

import java.time.LocalDate;

public class UnitOwner extends User {
    private String email;
    private String phone;
    private String ownerId;
    private LocalDate createdDate;
    private String createdBy;

    public UnitOwner(String userId, String username, String password, String role, String status,
                     String email, String phone, String ownerId, LocalDate createdDate, String createdBy) {
        super(userId, username, password, role, status);
        this.email = email;
        this.phone = phone;
        this.ownerId = ownerId;
        this.createdDate = createdDate;
        this.createdBy = createdBy;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public String toString() {
        return "UnitOwner{" +
                "userId='" + userId + "'" +
                ", username='" + username + "'" +
                ", role='" + role + "'" +
                ", status='" + status + "'" +
                ", email='" + email + "'" +
                ", phone='" + phone + "'" +
                ", ownerId='" + ownerId + "'" +
                ", createdDate=" + createdDate +
                ", createdBy='" + createdBy + "'" +
                '}';
    }
}
