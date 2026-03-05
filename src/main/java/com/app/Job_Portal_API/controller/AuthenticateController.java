package com.app.Job_Portal_API.controller;


import com.app.Job_Portal_API.dto.AuthRequest;
import com.app.Job_Portal_API.entity.User;
import com.app.Job_Portal_API.repository.UserRepository;
import com.app.Job_Portal_API.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticateController {

    private AuthenticationManager authenticationManager;
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;

    @Autowired
    public AuthenticateController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/signin")
    public ResponseEntity<String> authenticateUser(@RequestBody AuthRequest request){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        ); // authintication of springsecurity not apache tomcat


        final UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String token =  jwtUtil.generateToken(userDetails.getUsername());
        return ResponseEntity.ok(token);
    }

    @PostMapping("/signup")
    public ResponseEntity<String> registerUser(@RequestBody AuthRequest request){
        if(userRepository.existsByUsername(request.getUsername())) {
            return ResponseEntity.badRequest().body("User already exists");
        }
        final String encodedPassword = passwordEncoder.encode(request.getPassword());
        final User newUser = new User(null,request.getUsername(),encodedPassword, request.getRole());
        userRepository.save(newUser);

        return ResponseEntity.ok("Registration successful");
    }
}
