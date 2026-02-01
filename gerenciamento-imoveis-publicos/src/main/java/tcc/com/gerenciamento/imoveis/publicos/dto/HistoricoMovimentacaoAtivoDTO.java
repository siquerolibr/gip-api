package tcc.com.gerenciamento.imoveis.publicos.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class HistoricoMovimentacaoAtivoDTO {
    private Long id;
    private Long idAtivo;
    private Long idImovel;
    private LocalDate dataMovimentacao;
    private String descricao;
    private String criadoPor;
    private LocalDateTime dataHoraCriado;
    private String atualizadoPor;
    private LocalDateTime dataHoraAtualizado;
}
