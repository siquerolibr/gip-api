package tcc.com.gerenciamento.imoveis.publicos.dto.ativo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AtivoFiltroDTO {
    private Long idImovel;
    private String codigoPatrimonio;
    private String descricao;
    private String estadoConservacao;
    private String localizacaoAtual;
}