package tcc.com.gerenciamento.imoveis.publicos.dto.ativo;


import lombok.Data;
import tcc.com.gerenciamento.imoveis.publicos.model.Ativo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Data
public class AtivoDTO {

    private Long id;
    private Long idImovel;
    private String descricao;
    private String codigoPatrimonio;
    private String tipoAtivo;
    private BigDecimal valorAquisicao;
    private LocalDate dataAquisicao;
    private String estadoConservacao;
    private String localizacaoAtual;

    public AtivoDTO(Ativo ativo) {
        this.id = ativo.getId();
        this.idImovel = Objects.isNull(ativo.getImovel()) ? null : ativo.getImovel().getId();
        this.descricao = ativo.getDescricao();
        this.codigoPatrimonio = ativo.getCodigoPatrimonio();
        this.tipoAtivo = ativo.getTipoAtivo();
        this.valorAquisicao = ativo.getValorAquisicao();
        this.dataAquisicao = ativo.getDataAquisicao();
        this.estadoConservacao = ativo.getEstadoConservacao();
        this.localizacaoAtual = ativo.getLocalizacaoAtual();



    }
}