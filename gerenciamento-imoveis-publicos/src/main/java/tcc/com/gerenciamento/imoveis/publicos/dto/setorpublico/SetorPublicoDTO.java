package tcc.com.gerenciamento.imoveis.publicos.dto.setorpublico;

import lombok.Data;
import tcc.com.gerenciamento.imoveis.publicos.model.SetorPublico;

@Data
public class SetorPublicoDTO {

    private Long id;
    private String nome;

    public SetorPublicoDTO(SetorPublico setorPublico) {
        this.id = setorPublico.getId();
        this.nome = setorPublico.getNome();
    }
}
