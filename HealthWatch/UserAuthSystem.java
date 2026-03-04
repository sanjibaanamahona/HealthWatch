package HealthWatch;

import java.io.*;
import java.util.ArrayList;

public class UserAuthSystem {

    public static final String USER_FILE = "users.txt";

    
    public static class User {
        private String username;
        private String email;
        private String password;

        public User(String username, String email, String password) {
            this.username = username.trim();
            this.email = email.trim();
            this.password = password.trim();
        }

        public String getUsername() { return username; }
        public String getEmail() { return email; }
        public String getPassword() { return password; }

        // Save user as a single line: username|email|password
        @Override
        public String toString() {
            return username + "|" + email + "|" + password;
        }

        
        public static User fromString(String line) {
            String[] parts = line.split("\\|");
            if (parts.length == 3) {
                return new User(parts[0], parts[1], parts[2]);
            }
            return null;
        }
    }

    
    public static ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                User user = User.fromString(line);
                if (user != null) users.add(user);
            }
        } catch (IOException e) {
           
        }
        return users;
    }

    
    public static void saveUsers(ArrayList<User> users) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (User u : users) {
                bw.write(u.toString());
                bw.newLine();
            }
        }
    }

    
    public static boolean addUser(User newUser) throws IOException {
        ArrayList<User> users = loadUsers();
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(newUser.getUsername()) || u.getEmail().equalsIgnoreCase(newUser.getEmail())) {
                return false; // User exists
            }
        }
        users.add(newUser);
        saveUsers(users);
        return true;
    }

    
    public static boolean authenticate(String usernameOrEmail, String password) {
        ArrayList<User> users = loadUsers();
        for (User u : users) {
            if ((u.getUsername().equalsIgnoreCase(usernameOrEmail) || u.getEmail().equalsIgnoreCase(usernameOrEmail))
                    && u.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}
