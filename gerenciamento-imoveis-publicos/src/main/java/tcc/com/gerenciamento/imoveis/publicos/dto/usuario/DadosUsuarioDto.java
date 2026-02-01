package tcc.com.gerenciamento.imoveis.publicos.dto.usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Usuario;

/**
 * DTO para retornar os dados do usuário ao frontend.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DadosUsuarioDto {

    private Long id;
    private String nome;
    private String email;
    private String perfil;
    private Boolean ativo;

    public DadosUsuarioDto(Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
        this.perfil = usuario.getPerfil();
        this.ativo = usuario.getAtivo();
    }
}
