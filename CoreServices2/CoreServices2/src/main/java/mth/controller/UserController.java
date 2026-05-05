package mth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import mth.models.Users;
import mth.services.UsersService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UsersService usersService;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody Users user) {
        String response = usersService.signup(user);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signin")
    public ResponseEntity<String> signin(@RequestBody Users user) {
        String response = usersService.signin(user);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcomeNote() {
        return ResponseEntity.ok("hiiiii");
    }
}