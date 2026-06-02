package com.example.swiftdeliver.classes;

import java.io.Serializable;

public class Admin extends Person implements Serializable {

    public static Address address = new Address(12, "Husnain Street", "Lahore", "Pakistan");
    public static Admin admin = new Admin("Ahmad", "Khan", "ahmad03", "admin", "03125987635", address);
    private String profileImagePath = "/com/example/swiftdeliver/admin.png";

    public String getProfileImagePath() { return profileImagePath; }

    public void setProfileImagePath(String path) { profileImagePath = path; }

    public Admin(String firstName, String lastName, String username, String password, String phoneNo, Address address) {
        super(firstName, lastName, username, password, phoneNo, address);
    }

    public static Admin getAdmin() {
        return admin;
    }

}
