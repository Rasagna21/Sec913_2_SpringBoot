package mth.services;

import org.springframework.stereotype.Service;
import mth.models.Users;

@Service
public class UsersService {

    public String signup(Users user) {
        if (user == null) {
            return "User data is missing";
        }

        if (user.getUsername() == null || user.getPassword() == null) {
            return "Username or password is missing";
        }

        return "User registered successfully: " + user.getUsername();
    }

    public String signin(Users user) {
        if (user == null) {
            return "User data is missing";
        }

        if (user.getUsername() == null || user.getPassword() == null) {
            return "Invalid login data";
        }

        return "Login successful: " + user.getUsername();
    }
}