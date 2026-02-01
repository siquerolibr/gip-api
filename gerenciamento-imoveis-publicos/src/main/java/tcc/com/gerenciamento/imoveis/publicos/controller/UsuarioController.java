package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.CriarUsuarioDto;
import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.DadosUsuarioDto;
import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.SalvarUsuarioDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.TrocarSenhaDto;
import tcc.com.gerenciamento.imoveis.publicos.service.UsuarioService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping("/dados")
    public ResponseEntity<DadosUsuarioDto> getDadosUsuario() {
        return ResponseEntity.ok().body(service.getDadosDoUsuario(service.getUsuarioLogado().getId()));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<DadosUsuarioDto>> buscarUsuarioList(
            @RequestParam(name = "perfil", required = false) String perfil) {
        return ResponseEntity.ok(service.buscarUsuariosPorPerfil(perfil));
    }

    @GetMapping
    public ResponseEntity<Page<DadosUsuarioDto>> buscarUsuario(@RequestParam(name = "search") String search,
            Pageable pageable) {
        return ResponseEntity.ok(service.buscarUsuarios(search, pageable));
    }

    @PostMapping
    public ResponseEntity<SalvarUsuarioDTO> criarUsuario(@RequestBody SalvarUsuarioDTO data) {
        SalvarUsuarioDTO usuarioCriado = service.criarUsuario(data);
        return ResponseEntity.ok().body(usuarioCriado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/atualizar-senha-forcado")
    public ResponseEntity<Void> updateSenhaForcado(@RequestBody TrocarSenhaDto dados) {
        service.updateSenhaForcado(dados);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/atualizar-senha")
    public ResponseEntity<Void> updateSenha(@RequestBody TrocarSenhaDto dados) {
        // Chama o serviço para atualizar a senha do usuário
        service.updateSenha(dados);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/criar-usuario")
    public ResponseEntity<DadosUsuarioDto> criarUsuario(@RequestBody CriarUsuarioDto dados) {
        return ResponseEntity.ok().body(service.criarUsuario(dados));
    }

    @PutMapping("/dados")
    public ResponseEntity<DadosUsuarioDto> updateDadosUsuario(@RequestBody DadosUsuarioDto dados) {
        return ResponseEntity.ok().body(service.updateDadosUsuario(service.getUsuarioLogado().getId(), dados));
    }
}
