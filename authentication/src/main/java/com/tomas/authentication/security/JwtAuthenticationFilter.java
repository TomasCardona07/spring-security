package com.tomas.authentication.security;

import java.io.IOException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;

    public  JwtAuthenticationFilter(JwtService jwtService){
        this.jwtService = jwtService;
    }
    
    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
    ) throws ServletException, IOException{

        String authHeader = request.getHeader("Autorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) { // si es null o no tiene "Bearer " -> no mandó nada y sale del metodo
            filterChain.doFilter(request, response);
            return;
        }
        String token = authHeader.substring(7); //Le saca la cabecera: "Bearer " y deja el token limpio

        try {
            String username = jwtService.extractUsername(token);

            if (SecurityContextHolder.getContext().getAuthentication() == null) {//Revisa si ya estaba autenticado

                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                if (jwtService.isTokenValid(token, userDetails.getUsername())) {

            }







        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
