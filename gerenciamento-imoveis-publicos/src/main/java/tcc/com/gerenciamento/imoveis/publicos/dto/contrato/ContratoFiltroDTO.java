package tcc.com.gerenciamento.imoveis.publicos.dto.contrato;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContratoFiltroDTO {
    private String dataDeCorte;
    private String search;
    private String filtroTipoContrato;
    private Long filtroIdImovel;
    private String filtroContratante;
    private String filtroDataInicio;
    private String filtroDataTermino;
    private String filtroStatus;
    private String filtroNomeProprietario;
}
