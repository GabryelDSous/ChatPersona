package dev.gabryel.chatpersona.user.domain;

import java.util.UUID;

public class User {
    private UUID id;
    private String name;
    private String email;
    private String passwordHash;
    private UserRole role;

    public User(UUID id, String name, String email, String passwordHash, UserRole role) {
        this.id = id;
        changeName(name);
        changeEmail(email);
        changePassword(passwordHash);
        changeRole(role);
    }

    public void changeName(String newName) {
        if (newName == null || newName.isBlank() || newName.length() < 3) {
            throw new IllegalArgumentException("Name must be larger the 3 letters");
        }
        this.name = newName;
    }

    public void changeEmail(String newEmail) {
        if ( newEmail == null || newEmail.isBlank())
            throw new IllegalArgumentException("Email cannot be blank");
        String[] emailSplit = newEmail.split("@");
        if (emailSplit[0].length() < 5 || emailSplit[1].length() < 4) {
            throw new IllegalArgumentException("Email must be larger the 5 letters");
        }
        this.email = newEmail;
    }

    public void changePassword(String newPasswordHash) {
        this.passwordHash = newPasswordHash;
    }

    public static void verifyPassword(String password) {
        if (password.isBlank() || password.length() < 8) {
            throw new IllegalArgumentException("Password must be larger the 8 letters");
        }
    }

    private void changeRole(UserRole role) {
        if (role == null) {
            throw new IllegalArgumentException("Role must not be null");
        }
        this.role = role;
    }

    public void toPromote() {
        changeRole(UserRole.ADMIN);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public UserRole getRole() {
        return role;
    }
}
