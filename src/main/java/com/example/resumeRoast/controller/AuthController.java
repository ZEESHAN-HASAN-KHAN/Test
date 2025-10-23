package com.example.resumeRoast.controller;

import com.example.resumeRoast.model.User;
import com.example.resumeRoast.service.UserService;
import com.example.resumeRoast.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User userDto) {
        String username = userDto.getUsername();

        if (userService.isUserPresent(username)) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT) // 409 Conflict
                    .body("User already exists");
        }
        String encodedPassword=passwordEncoder.encode(userDto.getPassword());
        System.out.println(encodedPassword);
        userDto.setPassword(encodedPassword);
        userService.save(userDto);

        return ResponseEntity
                .status(HttpStatus.CREATED) // 201 Created
                .body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username=body.get("username");
        String password= body.get("password");
        System.out.println(password);
        if(userService.isUserPresent(username))
        {
            // user is present in our db generate jwt token
            Optional<User> user= userService.getUser(username);
            System.out.println(user.get().getPassword());
           if(!passwordEncoder.matches(password, user.get().getPassword()))
           {
               return ResponseEntity.notFound().build();
           }

            String token=jwtUtil.generateToken(body.get("username"));
            return ResponseEntity.ok(Map.of("token", token));
        }
        return ResponseEntity.notFound().build();
    }
}
