package tcc.com.gerenciamento.imoveis.publicos.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.CriarUsuarioDto;
import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.DadosUsuarioDto;
import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.SalvarUsuarioDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.usuario.TrocarSenhaDto;
import tcc.com.gerenciamento.imoveis.publicos.encoder.PasswordEncoder;
import tcc.com.gerenciamento.imoveis.publicos.model.Usuario;
import tcc.com.gerenciamento.imoveis.publicos.repository.UsuarioRepository;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public SalvarUsuarioDTO criarUsuario(SalvarUsuarioDTO data) {
        Usuario usuarioParaSalvar = data.toModel();
        repository.save(usuarioParaSalvar);
        return new SalvarUsuarioDTO(usuarioParaSalvar);
    }

    public void delete(Long id) {
        repository.findById(id).ifPresentOrElse(repository::delete,
                () -> {
                    throw new IllegalArgumentException("Usuário não encontrado com o ID: " + id);
                }
        );
    }

    @PostConstruct
    public void init() {
        log.info("Senha exemplo (criptografada): {}", passwordEncoder.encode("Senha123#"));
    }

    public Usuario getUsuarioLogado() {
        return (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    public Usuario getUsuarioPorId(Long idUsuario) {
        return repository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
    }

    public DadosUsuarioDto getDadosDoUsuario(Long idUsuario) {
        Usuario usuario = getUsuarioPorId(idUsuario);
        return new DadosUsuarioDto(usuario);
    }

    public DadosUsuarioDto updateDadosUsuario(Long idUsuario, DadosUsuarioDto dados) {
        Usuario usuario = getUsuarioPorId(idUsuario);
        usuario.setNome(dados.getNome());
        usuario.setEmail(dados.getEmail());
        repository.save(usuario);
        return new DadosUsuarioDto(usuario);
    }

    public void updateSenha(TrocarSenhaDto dados) {
        Usuario usuario = getUsuarioLogado();

        validarSenhaRepetida(dados.getNovaSenha(), dados.getSenhaRepetida());
        validarSenhaAtual(usuario.getSenha(), dados.getSenhaAtual());

        usuario.setSenha(passwordEncoder.encode(dados.getNovaSenha()));
        repository.save(usuario);
    }

    public void updateSenhaForcado(TrocarSenhaDto dados) {
        Usuario usuario = getUsuarioPorId(dados.getIdUsuario());
        usuario.setSenha(passwordEncoder.encode(dados.getNovaSenha()));
        repository.save(usuario);
    }

    private void validarSenhaAtual(String senhaAtualHash, String senhaAtualDigitada) {
        if (!passwordEncoder.matches(senhaAtualDigitada, senhaAtualHash)) {
            throw new RuntimeException("Senha atual incorreta.");
        }
    }

    private void validarSenhaRepetida(String novaSenha, String senhaRepetida) {
        if (!novaSenha.equals(senhaRepetida)) {
            throw new RuntimeException("As senhas não coincidem.");
        }
    }

    private void validarEmailDuplicado(String email) {
        if (repository.findByEmailIgnoreCase(email).isPresent()) {
            throw new RuntimeException("Email já existe.");
        }
    }

    public List<DadosUsuarioDto> buscarUsuarios(String search) {
        return repository.buscarTodosUsuarios(search).stream()
                .map(DadosUsuarioDto::new)
                .collect(Collectors.toList());
    }
    
    public List<DadosUsuarioDto> buscarUsuariosPorPerfil(String perfil) {
        if (perfil != null && !perfil.isBlank() && !repository.existsByPerfilIgnoreCase(perfil)) {
            throw new RuntimeException("Perfil não encontrado: " + perfil);
        }
        return repository.buscarUsuariosPorPerfil(perfil).stream()
                .map(DadosUsuarioDto::new)
                .collect(Collectors.toList());
    }

    public Page<DadosUsuarioDto> buscarUsuarios(String search, Pageable pageable) {
        return repository.buscarUsuariosPaginado(search, pageable)
                .map(DadosUsuarioDto::new);
    }

    public DadosUsuarioDto criarUsuario(CriarUsuarioDto dados) {
        validarEmailDuplicado(dados.getEmail());

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(dados.getNome());
        novoUsuario.setEmail(dados.getEmail());
        novoUsuario.setPerfil(dados.getPerfil());
        novoUsuario.setSenha(passwordEncoder.encode(dados.getSenha()));
        novoUsuario.setAtivo(true);

        repository.save(novoUsuario);
        return new DadosUsuarioDto(novoUsuario);
    }
}
