package com.tomas.authentication;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

public class PruebaAutenticacion {
    
    public void checkAuthentication(){
        SecurityContext context = SecurityContextHolder.getContext(); //Extrae el contexto
        Authentication auth = context.getAuthentication(); //guarda la autenticacion(informacion)
        System.out.println(auth.getName());
        System.out.println(auth.getCredentials());
    }

    public void authenticate(AuthenticationManager manager){
        UsernamePasswordAuthenticationToken token =
            new UsernamePasswordAuthenticationToken(
                "holaa",
                "123456"
            );
        Authentication authentication = manager.authenticate(token);
    }

    public void checkProvider(AuthenticationProvider provider){
        boolean support = provider.supports(UsernamePasswordAuthenticationToken.class); //Verifica si el proveedor soporta la clase
        System.out.println(support);
    }
}
