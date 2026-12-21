package com.tomas.authentication.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import com.tomas.authentication.security.JwtService;

public class AuthService {
    
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService){
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    //Inicio de sesion
    public String login(LoginRequest request){
        Authentication authentication = authenticationManager.authenticate( //DAO
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );
        return jwtService.generateToken(request.getUsername());
    }
}
