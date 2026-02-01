package tcc.com.gerenciamento.imoveis.publicos.dto.ativo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Ativo;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalvarAtivoDTO {

    private Long id;
    private Long idImovel;
    private String codigoPatrimonio;
    private String descricao;
    private String tipoAtivo;
    private BigDecimal valorAquisicao;
    private LocalDate dataAquisicao;
    private String estadoConservacao;
    private String localizacaoAtual;

    public SalvarAtivoDTO(Ativo ativo) {
        this.id = ativo.getId();
        this.idImovel = ativo.getImovel().getId();
        this.codigoPatrimonio = ativo.getCodigoPatrimonio();
        this.descricao = ativo.getDescricao();
        this.tipoAtivo = ativo.getTipoAtivo();
        this.valorAquisicao = ativo.getValorAquisicao();
        this.dataAquisicao = ativo.getDataAquisicao();
        this.estadoConservacao = ativo.getEstadoConservacao();
        this.localizacaoAtual = ativo.getLocalizacaoAtual();
    }

    public Ativo toModel() {
        Ativo ativo = new Ativo();
        ativo.setId(this.id);
        ativo.setCodigoPatrimonio(this.codigoPatrimonio);
        ativo.setDescricao(this.descricao);
        ativo.setTipoAtivo(this.tipoAtivo);
        ativo.setValorAquisicao(this.valorAquisicao);
        ativo.setDataAquisicao(this.dataAquisicao);
        ativo.setEstadoConservacao(this.estadoConservacao);
        ativo.setLocalizacaoAtual(this.localizacaoAtual);
        return ativo;
    }
}