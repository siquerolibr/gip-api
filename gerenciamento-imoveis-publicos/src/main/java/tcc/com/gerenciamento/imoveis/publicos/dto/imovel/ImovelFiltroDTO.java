package tcc.com.gerenciamento.imoveis.publicos.dto.imovel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImovelFiltroDTO {
    private String search;
    private String filtroCodigoImovel;
    private String filtroEndereco;
    private String filtroProprietario;
    private String filtroSituacao;
    private String filtroTipoUso;
    private Long filtroSetorPublico;
}
