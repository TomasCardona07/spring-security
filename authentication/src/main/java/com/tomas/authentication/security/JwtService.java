package com.tomas.authentication.security;

import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import io.jsonwebtoken.security.Keys;

public class JwtService {
    
    @Value("${security.jwt.secret}")
    private String secretToken;

    private SecretKey getSignInKey(){
        byte[] keyBytes = secretToken.getBytes(StandardCharsets.UTF_8); //convierte la clave secreta a byte
        return Keys.hmacShaKeyFor(keyBytes); //convierte los bytes en objeto SecretKey (clave criptografica)
    }
}
