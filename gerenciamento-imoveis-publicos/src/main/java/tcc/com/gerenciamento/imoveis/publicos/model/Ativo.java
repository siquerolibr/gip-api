package tcc.com.gerenciamento.imoveis.publicos.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "ativos")
public class Ativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "criado_por")
    private String criadoPor;

    @Column(name = "dt_hr_criado")
    private LocalDateTime dtHrCriado;

    @Column(name = "atualizado_por")
    private String atualizadoPor;

    @Column(name = "dt_hr_atualizado")
    private LocalDateTime dtHrAtualizado;

    @ManyToOne
    @JoinColumn(name = "id_imovel")
    private Imovel imovel;

    @Column(name = "codigo_patrimonio")
    private String codigoPatrimonio;

    private String descricao;

    @Column(name = "tipo_ativo")
    private String tipoAtivo;

    @Column(name = "valor_aquisicao")
    private BigDecimal valorAquisicao;

    @Column(name = "data_aquisicao")
    private LocalDate dataAquisicao;

    @Column(name = "estado_conservacao")
    private String estadoConservacao;

    @Column(name = "localizacao_atual")
    private String localizacaoAtual;
}
