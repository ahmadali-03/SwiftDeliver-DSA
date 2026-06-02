package com.example.swiftdeliver.database;

import com.example.swiftdeliver.classes.User;
import com.example.swiftdeliver.utils.UserLinkedList;
import java.io.*;

public class UserDatabase {

    public static UserLinkedList users = new UserLinkedList();
    public static final String FILE_NAME = "Users.dat";

    public static void saveUsers() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(users);
            oos.writeInt(User.userCount);
        }
    }

    public static void loadUsers() throws IOException, ClassNotFoundException {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No user file found. Starting with empty list.");
            users = new UserLinkedList();
            return;
        } else {
            System.out.println("Loading users from file.");
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            users = (UserLinkedList) ois.readObject();
            User.userCount = ois.readInt();
        }

    }

}
