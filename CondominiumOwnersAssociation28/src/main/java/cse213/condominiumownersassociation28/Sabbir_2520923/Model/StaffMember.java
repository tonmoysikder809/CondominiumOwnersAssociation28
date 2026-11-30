package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import cse213.condominiumownersassociation28.Shared.User;

import java.time.LocalDate;


public class StaffMember extends User {
    private String email;
    private String phone;
    private LocalDate createdDate;
    private String createdBy;

    public StaffMember(String userId, String username, String password, String role, String status,
                       String email, String phone, LocalDate createdDate, String createdBy) {
        super(userId, username, password, role, status);
        this.email = email;
        this.phone = phone;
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
        return "StaffMember{" +
                "userId='" + userId + "'" +
                ", username='" + username + "'" +
                ", role='" + role + "'" +
                ", status='" + status + "'" +
                ", email='" + email + "'" +
                ", phone='" + phone + "'" +
                ", createdDate=" + createdDate +
                ", createdBy='" + createdBy + "'" +
                '}';
    }
}
