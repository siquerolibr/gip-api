package tcc.com.gerenciamento.imoveis.publicos.dto.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO utilizado para trocar a senha de um usuário.
 */
@Data
public class TrocarSenhaDto {

    @NotNull(message = "O ID do usuário é obrigatório para troca forçada de senha.")
    private Long idUsuario;

    @NotBlank(message = "A senha atual é obrigatória.")
    private String senhaAtual;

    @NotBlank(message = "A nova senha é obrigatória.")
    @Size(min = 8, message = "A nova senha deve ter no mínimo 8 caracteres.")
    private String novaSenha;

    @NotBlank(message = "É necessário repetir a nova senha.")
    private String senhaRepetida;
}
