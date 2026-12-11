package com.tomas.authentication;

import java.util.Collections;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

public class MiAuthenticationProvider implements AuthenticationProvider {

    //Valida credenciales y devuelve autenticacion
    @Override
    public @Nullable Authentication authenticate(Authentication arg0) throws AuthenticationException {
        Object principal = arg0.getPrincipal();
        Object credenciales = arg0.getCredentials();
        String correctUser = "tomas";
        String correctPassword = "123456";

        if (!principal.equals(correctUser) || !credenciales.toString().equals(correctPassword)) {
            throw new BadCredentialsException("Esta malo socio");
        }
        return UsernamePasswordAuthenticationToken.authenticated(
            principal, 
            null,
            Collections.emptyList());
    }

    //Verifica si la clase soporta el tipo de autenticacion
    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }

    @Bean
    MiAuthenticationProvider miAuthenticationProvider(){
        return new MiAuthenticationProvider();
    }

}
