package com.security.seguridad.jwt;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.security.seguridad.cuenta.ICuentaRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;

@Service

public class JwtService {//clase encargada de generar tokens jwt leer informacion y validar tokens

    private final ICuentaRepository cuentaRepository;
    //private final BibliotecaSecurityApplication application;
  @Value("${app.security.jwt.secret}")  //lee el secreet 
  private String secret;
  @Value("${app.security.jwt.expiration-minutes}") 
  private long expirationMinutes; // lee la duracion del token 

    JwtService( ICuentaRepository cuentaRepository) {
      //  this.application = application;
        this.cuentaRepository = cuentaRepository;
        
    }

  private SecretKey key() {  // llave secreta para firmar el token se firma con algoritmoHMAC SHA (HS256). spring necesita la llave convertida en secretkey 
    return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  }

  public String generateToken(String username, String... roles) {  //crea un jwt pone username roles fecha, expiracion lo firma y lo convierte y retorna 
    Instant now = Instant.now();
    return Jwts.builder()
      .setSubject(username)
      .claim("roles", roles)
      .setIssuedAt(Date.from(now))
      .setExpiration(Date.from(now.plusSeconds(expirationMinutes * 60)))
      .signWith(key())
      .compact();
  }

  public String extractUsername(String token) { // lee el usuario , guardo el username y aqui lo recupera 
    return Jwts.parserBuilder()
    		.setSigningKey(key())
    		.build()
    		.parseClaimsJws(token)
    		.getBody().getSubject();
  }

  public boolean isValid(String token, String expectedUsername) {// valida el token que el username dentro del token coincida, que no este expirado  y la firma sea correcta
    var payload = Jwts.parserBuilder()
    		.setSigningKey(key())
    		.build()
    		.parseClaimsJws(token)// si no es lanza parseclaimsjws
    		.getBody();
    
    return expectedUsername.equals(payload.getSubject()) && payload.getExpiration().after(new Date());
  }
}
