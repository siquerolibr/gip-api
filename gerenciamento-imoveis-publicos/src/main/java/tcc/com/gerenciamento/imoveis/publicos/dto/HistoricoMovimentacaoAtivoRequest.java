package tcc.com.gerenciamento.imoveis.publicos.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class HistoricoMovimentacaoAtivoRequest {
    private Long idAtivo;
    private Long idImovel;
    private LocalDate dataMovimentacao;
    private String descricao;
}
