package tcc.com.gerenciamento.imoveis.publicos.dto.manutencao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Manutencao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalvarManutencaoDTO {

    private Long id;
    private String criadoPor;
    private LocalDateTime dtHrCriado;
    private String atualizadoPor;
    private LocalDateTime dtHrAtualizado;
    private Long idImovel;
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

    public SalvarManutencaoDTO(Manutencao manutencao) {
        this.id = manutencao.getId();
        this.criadoPor = manutencao.getCriadoPor();
        this.dtHrCriado = manutencao.getDtHrCriado();
        this.atualizadoPor = manutencao.getAtualizadoPor();
        this.dtHrAtualizado = manutencao.getDtHrAtualizado();
        this.idImovel = manutencao.getImovel() != null ? manutencao.getImovel().getId() : null;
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
    
    public Manutencao toModel() {
        Manutencao manutencao = new Manutencao();
        manutencao.setId(this.id);
        manutencao.setCriadoPor(this.criadoPor);
        manutencao.setDtHrCriado(this.dtHrCriado);
        manutencao.setAtualizadoPor(this.atualizadoPor);
        manutencao.setDtHrAtualizado(this.dtHrAtualizado);
        manutencao.setTipoManutencoes(this.tipoManutencoes);
        manutencao.setDataSolicitacao(this.dataSolicitacao);
        manutencao.setDataInicioExecucao(this.dataInicioExecucao);
        manutencao.setDataFinalizacaoExecucao(this.dataFinalizacaoExecucao);
        manutencao.setIdUsuarioAprovador(this.idUsuarioAprovador);
        manutencao.setDescricao(this.descricao);
        manutencao.setValorOrcado(this.valorOrcado);
        manutencao.setValorGasto(this.valorGasto);
        manutencao.setNomeFornecedor(this.nomeFornecedor);
        manutencao.setStatus(this.status);
        manutencao.setResponsavel(this.responsavel);

        return manutencao;
    }
}
