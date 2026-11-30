package cse213.condominiumownersassociation28.Shared;

import cse213.condominiumownersassociation28.Utility.BinaryFileUtil;
import cse213.condominiumownersassociation28.Utility.SessionManager;

import java.io.Serializable;
import java.util.ArrayList;

public abstract class User implements Serializable {
    protected String userId, username, password, role, status;

    public User(String userId, String username, String password, String role, String status) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.status = status;
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getStatus() {
        return status;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public boolean login(String u, String p) {
        return userId.equals(u) && password.equals(p) && status.equals("Active");
    }

    public void logout() {
        SessionManager.clearSession();
    }

    public boolean changePassword(String oldPwd, String newPwd) {
        if (!password.equals(oldPwd)) {
            return false;
        }
        ArrayList<User> users = BinaryFileUtil.readList("BinFiles/User.bin");
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                user.setPassword(newPwd);
            }
        }
        BinaryFileUtil.saveList("BinFiles/User.bin", users);
        password = newPwd;
        return true;
    }
}
