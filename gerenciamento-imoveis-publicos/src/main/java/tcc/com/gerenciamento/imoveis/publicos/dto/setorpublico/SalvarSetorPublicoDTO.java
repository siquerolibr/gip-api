package tcc.com.gerenciamento.imoveis.publicos.dto.setorpublico;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.SetorPublico;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalvarSetorPublicoDTO {

    private Long id;
    private String nome;

    public SalvarSetorPublicoDTO(SetorPublico setorPublico) {
        this.id = setorPublico.getId();
        this.nome = setorPublico.getNome();
    }

    public SetorPublico toModel() {
        SetorPublico setorPublico = new SetorPublico();
        setorPublico.setId(this.id);
        setorPublico.setNome(this.nome);
        return setorPublico;
    }
}
