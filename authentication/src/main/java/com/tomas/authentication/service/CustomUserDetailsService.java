package com.tomas.authentication.service;

import com.tomas.authentication.model.Usuario;
import com.tomas.authentication.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService { //Interfaz UserDetailsService implementa UserDetails

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) { //Interfaz

        Usuario usuario = usuarioRepository.findByName(username)
            .orElseThrow(() ->
                new UsernameNotFoundException("Usuario no encontrado")
            );

        return User.withUsername(usuario
            .getName()) //User representa el usuario de spring security
            .password(usuario.getPassword())
            .roles("USER") //se pone prefijo "ROLE_" adelante
            .build();
    }
}