package com.fundbook.model;

public class User {
    private String username;
    private String password;
    private String ledgerId;

    public User(String username, String password, String ledgerId) {
        this.username = username;
        this.password = password;
        this.ledgerId = ledgerId;
    }

    public String getUsername() { return username; }
    public boolean checkPassword(String p) { return password.equals(p); }
    public String getLedgerId() { return ledgerId; }
}