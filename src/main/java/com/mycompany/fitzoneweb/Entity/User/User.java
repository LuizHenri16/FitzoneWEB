package com.mycompany.fitzoneweb.Entity.User;

import com.mycompany.fitzoneweb.Enums.Access;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import static  com.mycompany.fitzoneweb.Security.Criptography.SHA256.toSHA256;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String username;
    private String password;
    private Access access;

    public User(String username, String password, Access access) {
        this.username = username;
        this.password =  toSHA256(password);
        this.access = access;
    }
}
