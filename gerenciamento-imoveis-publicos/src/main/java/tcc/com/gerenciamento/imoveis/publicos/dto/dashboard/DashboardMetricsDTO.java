package tcc.com.gerenciamento.imoveis.publicos.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardMetricsDTO {
    private Long totalImoveis;
    private Long manutencoesAndamento;
    private Long contratosAtivos;
    private BigDecimal gastosManutencao;
    private List<DashboardImoveisMapaDTO> imoveisMapa;
}
