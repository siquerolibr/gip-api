package tcc.com.gerenciamento.imoveis.publicos.dto.manutencao;

import lombok.Data;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.model.Manutencao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ManutencaoDTO {

    private Long id;
    private String tipo;
    private String criadoPor;
    private LocalDateTime dtHrCriado;
    private String atualizadoPor;
    private LocalDateTime dtHrAtualizado;
    private Imovel imovel;
    private String tipoManutencoes;
    private LocalDate dataSolicitacao;
    private LocalDate dataInicioExecucao;
    private LocalDate dataFinalizacaoExecucao;
    private Long idUsuarioAprovador;
    private String descricao;
    private BigDecimal valorOrcado;
    private BigDecimal valorGasto;
    private String nomeFornecedor;
    private String status;
    private String responsavel;

    public ManutencaoDTO(Manutencao manutencao) {
        this.id = manutencao.getId();
        this.tipo = manutencao.getTipo();
        this.criadoPor = manutencao.getCriadoPor();
        this.dtHrCriado = manutencao.getDtHrCriado();
        this.atualizadoPor = manutencao.getAtualizadoPor();
        this.dtHrAtualizado = manutencao.getDtHrAtualizado();
        this.imovel = manutencao.getImovel();
        this.tipoManutencoes = manutencao.getTipoManutencoes();
        this.dataSolicitacao = manutencao.getDataSolicitacao();
        this.dataInicioExecucao = manutencao.getDataInicioExecucao();
        this.dataFinalizacaoExecucao = manutencao.getDataFinalizacaoExecucao();
        this.idUsuarioAprovador = manutencao.getIdUsuarioAprovador();
        this.descricao = manutencao.getDescricao();
        this.valorOrcado = manutencao.getValorOrcado();
        this.valorGasto = manutencao.getValorGasto();
        this.nomeFornecedor = manutencao.getNomeFornecedor();
        this.status = manutencao.getStatus();
        this.responsavel = manutencao.getResponsavel();
    }
}
