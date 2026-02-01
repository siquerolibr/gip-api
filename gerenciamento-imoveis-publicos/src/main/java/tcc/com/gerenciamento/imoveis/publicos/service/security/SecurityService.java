package tcc.com.gerenciamento.imoveis.publicos.service.security;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import tcc.com.gerenciamento.imoveis.publicos.exception.BusinessException;
import tcc.com.gerenciamento.imoveis.publicos.exception.BusinessExceptionEnum;
import tcc.com.gerenciamento.imoveis.publicos.model.Usuario;
import tcc.com.gerenciamento.imoveis.publicos.utils.TokenUtils;

import java.util.Map;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class SecurityService {

    private final AuthenticationManager authenticationManager;
    private final TokenUtils tokenUtils;

    public String criarToken(String email, String senha, Long tempoEmSegundos) {
        try {
            Long tempoPadrao = 8640000000L; // 24 horas

            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(email, senha);

            Authentication authentication = authenticationManager.authenticate(authenticationToken);
            Usuario userDetails = (Usuario) authentication.getPrincipal();

            String jwtToken = tokenUtils.gerarJwtToken(userDetails,
                    Optional.ofNullable(tempoPadrao).orElse(tempoPadrao));

            SecurityContextHolder.getContext().setAuthentication(authentication);

            return jwtToken;

        } catch (Exception e) {
            throw new BusinessException(BusinessExceptionEnum.USUARIO_OU_SENHA_INVALIDOS);
        }
    }


    public Map<String, Object> clarify(String token) {
        return tokenUtils.getClaims(token);
    }
}
