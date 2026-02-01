package tcc.com.gerenciamento.imoveis.publicos.controller;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;
import tcc.com.gerenciamento.imoveis.publicos.encoder.PasswordEncoder;
import tcc.com.gerenciamento.imoveis.publicos.service.security.SecurityService;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/security")
@RequiredArgsConstructor
public class SecurityController {

    private final SecurityService service;

    @PostConstruct
    public void init() {
        log.info("Encrypt {}", new PasswordEncoder().encode("senha123@"));
    }

    @GetMapping("/criar-token")
    public ResponseEntity<Map<String, Object>> criarToken(@RequestParam("usuario") String usuario,
                                                          @RequestParam("senha") String senha,
                                                          @RequestParam(value = "tempoEmSegundos", required = false) Long tempoEmSegundos) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("token", service.criarToken(usuario, senha, tempoEmSegundos));
        return ResponseEntity.ok().body(resposta);
    }

    @GetMapping("/clarify")
    public ResponseEntity<Map<String, Object>> criarToken(HttpServletRequest httpServletRequest) {
        String token = httpServletRequest.getHeader("x-auth-token").replace("\"", "");
        return ResponseEntity.ok().body(service.clarify(token));
    }
}

