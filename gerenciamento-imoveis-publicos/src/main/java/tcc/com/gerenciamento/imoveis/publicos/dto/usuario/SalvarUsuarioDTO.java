package tcc.com.gerenciamento.imoveis.publicos.dto.usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Usuario;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalvarUsuarioDTO {

    private Long id;
    private String nome;
    private String email;
    private String senha;
    private String perfil;
    private Boolean ativo;

    public SalvarUsuarioDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
        this.senha = usuario.getSenha();
        this.perfil = usuario.getPerfil();
        this.ativo = usuario.getAtivo();
    }

    public Usuario toModel() {
        Usuario usuario = new Usuario();
        usuario.setId(this.id);
        usuario.setNome(this.nome);
        usuario.setEmail(this.email);
        usuario.setSenha(this.senha);
        usuario.setPerfil(this.perfil);
        usuario.setAtivo(this.ativo != null ? this.ativo : true);
        return usuario;
    }
}
