package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import cse213.condominiumownersassociation28.Shared.User;
import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;

import java.time.LocalDate;
import java.util.ArrayList;


public class OwnerCondominiumManager extends User {
    private String email;
    private String phone;

    public OwnerCondominiumManager(String userId, String username, String password, String role, String status,
                                   String email, String phone) {
        super(userId, username, password, role, status);
        this.email = email;
        this.phone = phone;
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

    @Override
    public String toString() {
        return "OwnerCondominiumManager{" +
                "userId='" + userId + "'" +
                ", username='" + username + "'" +
                ", role='" + role + "'" +
                ", status='" + status + "'" +
                ", email='" + email + "'" +
                ", phone='" + phone + "'" +
                '}';
    }

        public User createUserAccount (String role, String linkedOwnerId, String fullName,
                String email, String phone, String temporaryPassword){

            ArrayList<User> userList = BinaryFileUtil.readList("BinFiles/User.bin");


            for (User user : userList) {
                String existingEmail = "";
                if (user instanceof UnitOwner) {
                    existingEmail = ((UnitOwner) user).getEmail();
                } else if (user instanceof StaffMember) {
                    existingEmail = ((StaffMember) user).getEmail();
                } else if (user instanceof OwnerCondominiumManager) {
                    existingEmail = ((OwnerCondominiumManager) user).getEmail();
                }
                if (existingEmail != null && existingEmail.equalsIgnoreCase(email)) {
                    return null;
                }
            }


            if (role.equals("Unit Owner")) {
                boolean ownerIsActive = false;
                ArrayList<Owner> ownerList = BinaryFileUtil.readList("BinFiles/Owner.bin");
                for (Owner owner : ownerList) {
                    if (owner.getOwnerId().equals(linkedOwnerId) && owner.getStatus().equals("Active")) {
                        ownerIsActive = true;
                    }
                }
                if (!ownerIsActive) {
                    return null;
                }

                for (User user : userList) {
                    if (user instanceof UnitOwner && ((UnitOwner) user).getOwnerId().equals(linkedOwnerId)) {
                        return null;
                    }
                }
            }


            int number = userList.size() + 1;
            String newUserId = String.format("USR-%03d", number);
            boolean idUsed = true;
            while (idUsed) {
                idUsed = false;
                for (User user : userList) {
                    if (user.getUserId().equals(newUserId)) {
                        idUsed = true;
                    }
                }
                if (idUsed) {
                    number++;
                    newUserId = String.format("USR-%03d", number);
                }
            }


            User newUser;
            if (role.equals("Unit Owner")) {
                newUser = new UnitOwner(newUserId, fullName, temporaryPassword, role, "Active",
                        email, phone, linkedOwnerId, LocalDate.now(), this.getUserId());
            } else {
                newUser = new StaffMember(newUserId, fullName, temporaryPassword, role, "Active",
                        email, phone, LocalDate.now(), this.getUserId());
            }

            userList.add(newUser);
            BinaryFileUtil.saveList("BinFiles/User.bin", userList);
            return newUser;
        }
    }
