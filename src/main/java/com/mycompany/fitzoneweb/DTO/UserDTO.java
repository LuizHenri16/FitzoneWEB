package com.mycompany.fitzoneweb.DTO;

public class UserDTO {

    private String username;
    private String password;
    private String access;

    public UserDTO(String username, String password, String access) {
        this.username = username;
        this.password = password;
        this.access = access;
    }

    public String getUsername() {
        return username;
    }

    public String getAccess() {
        return access;
    }

    public String getPassword() {
        return password;
    }
}
