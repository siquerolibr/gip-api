package tcc.com.gerenciamento.imoveis.publicos.Filter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.filter.OncePerRequestFilter;
import tcc.com.gerenciamento.imoveis.publicos.model.Usuario;
import tcc.com.gerenciamento.imoveis.publicos.utils.TokenUtils;

import java.io.IOException;

@RequiredArgsConstructor
public class JwtRequestFilter extends OncePerRequestFilter {

    private final TokenUtils tokenUtils;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        String jwtToken = pegarToken(request);

        if(tokenUtils.validarToken(jwtToken)) {
            Claims claims = tokenUtils.getClaims(jwtToken);
            String username = tokenUtils.getUsername(jwtToken);
            Usuario userDetails = (Usuario) userDetailsService.loadUserByUsername(username);
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        chain.doFilter(request, response);
    }

    private String pegarToken(HttpServletRequest request) {
        return request.getHeader("x-auth-token");
    }
}