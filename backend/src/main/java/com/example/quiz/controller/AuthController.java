package com.example.quiz.controller;
 import com.example.quiz.dto.AuthResponse;
import com.example.quiz.dto.LoginRequest;
import com.example.quiz.dto.RegisterRequest;
import com.example.quiz.entity.User;
import com.example.quiz.security.JwtService;
import com.example.quiz.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

private final UserService service;
private final JwtService jwtService;

public AuthController(UserService service, JwtService jwtService){
    this.service = service;
    this.jwtService = jwtService;
}

    // REGISTER
  

@PostMapping("/register")
public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {

   User user = service.register(
        request.getName(),
        request.getEmail(),
        request.getPassword()
);

    String token = jwtService.generateToken(user.getEmail());

    return ResponseEntity.ok(new AuthResponse(token));
}



    // LOGIN
@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request){

    var optionalUser = service.login(request.getEmail(), request.getPassword());

    if(optionalUser.isEmpty()){
        return ResponseEntity.status(401).body("Email ou mot de passe incorrect");
    }

    User user = optionalUser.get();

    String token = jwtService.generateToken(user.getEmail());

    return ResponseEntity.ok(new AuthResponse(token));
}




}
