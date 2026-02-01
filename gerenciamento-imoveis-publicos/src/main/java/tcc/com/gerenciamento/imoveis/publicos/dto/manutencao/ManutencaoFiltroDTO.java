package tcc.com.gerenciamento.imoveis.publicos.dto.manutencao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ManutencaoFiltroDTO {
    private String filtroCodigoImovel;
    private String filtroTipoManutencao;
    private String filtroResponsavel;
    private String filtroStatus;
    private Long filtroIdAprovador;
}
