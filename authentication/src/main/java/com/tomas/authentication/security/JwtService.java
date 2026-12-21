package com.tomas.authentication.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtService {
    
    @Value("${security.jwt.secret}")
    private String secretToken;

    private SecretKey getSignInKey(){
        byte[] keyBytes = secretToken.getBytes(StandardCharsets.UTF_8); //convierte la clave secreta a byte
        return Keys.hmacShaKeyFor(keyBytes); //convierte los bytes en objeto SecretKey (clave criptografica)
    }

    //Ejemplo con acceso de 1 hora
    //metodo que se usa para crear token
    public String generateToken(String username){
        Long horaActual = System.currentTimeMillis(); //Hora actual en milisegundos
        Long enUnaHora = 1000L * 60 * 60; //hora en milisegundos (1000 ms × 60 seg × 60 min)

        return Jwts.builder()
            .subject(username) //nombre usuario
            .issuedAt(new Date(horaActual)) //hora de creacion
            .expiration(new Date(horaActual + enUnaHora)) //Hora de vencimiento
            .signWith(getSignInKey()) //Firma usando la clave criptográfica
            .compact(); //convierte a texto
    }

    //metodo para verificar por peticion
    public Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(getSignInKey()) //verifica si el token fue manipulado o alterado
                .build()
                .parseSignedClaims(token) //Compara con la clave criptografica si coincide con los tiempos, falsificado o dañado 
                .getPayload();//extrae el payload y lo devuelve como claims
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }
}
