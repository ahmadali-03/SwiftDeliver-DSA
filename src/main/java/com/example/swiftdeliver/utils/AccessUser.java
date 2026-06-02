package com.example.swiftdeliver.utils;

import com.example.swiftdeliver.classes.User;
import com.example.swiftdeliver.database.UserDatabase;

import java.io.IOException;

public class AccessUser {

    private static User loggedInUser;

    public static void setUser(User user) {
        loggedInUser = user;
    }

    public static User getUser() {
        return loggedInUser;
    }

    public static User getUserByUsername(String username) {
        UserLinkedList.Node current = UserDatabase.users.getHead(); // assuming you have getHead() in UserLinkedList
        while (current != null) {
            if (current.getData().getUsername().equals(username)) {
                return current.getData();
            }
            current = current.getNext();
        }
        return null;
    }

    public static boolean updateUser(User user) throws IOException {
        if (user == null) return false;
        user.setFirstName(user.getFirstName());
        user.setLastName(user.getLastName());
        user.setUsername(user.getUsername());
        user.setBalance(user.getBalance());
        user.setPhoneNo(user.getPhoneNo());
        user.setAddress(user.getAddress());

        UserDatabase.saveUsers();


        return true;
    }

    public static void clear() {
        loggedInUser = null;
    }
}
