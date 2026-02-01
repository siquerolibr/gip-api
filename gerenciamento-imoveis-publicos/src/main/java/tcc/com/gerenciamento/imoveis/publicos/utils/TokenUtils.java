package tcc.com.gerenciamento.imoveis.publicos.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tcc.com.gerenciamento.imoveis.publicos.model.Usuario;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class TokenUtils {

    @Value("${jwt-secret}")
    private String jwtSecret;


    public String gerarJwtToken(Usuario usuario, Long tempoEmSegundos) {
        final Date dataDeExpiracao = new Date(System.currentTimeMillis() + (tempoEmSegundos * 1000));

        Map<String, Object> claims = new HashMap<>();
        claims.put("email", usuario.getEmail());
        claims.put("nome", usuario.getNome());
        claims.put("perfil", usuario.getPerfil());

        return Jwts.builder()
                .setSubject(usuario.getEmail()) // <== Usando o email como identificador
                .addClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(dataDeExpiracao)
                .signWith(SignatureAlgorithm.HS512, jwtSecret)
                .compact();
    }


    public boolean validarToken(String jwtToken) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(jwtToken);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }



    public String getUsername(String jwtToken) {
        return getClaims(jwtToken).getSubject();
    }


    public Claims getClaims(String jwtToken) {
        return Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(jwtToken).getBody();
    }
}
