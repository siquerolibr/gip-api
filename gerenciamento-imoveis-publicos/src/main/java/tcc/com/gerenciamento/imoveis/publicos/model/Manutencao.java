package tcc.com.gerenciamento.imoveis.publicos.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "manutencoes")
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "id_usuario_aprovador")
    private Long idUsuarioAprovador;

    @Column(name = "criado_por")
    private String criadoPor;

    @CreationTimestamp
    @Column(name = "dt_hr_criado")
    private LocalDateTime dtHrCriado;

    @Column(name = "atualizado_por")
    private String atualizadoPor;

    @UpdateTimestamp
    @Column(name = "dt_hr_atualizado")
    private LocalDateTime dtHrAtualizado;

    @ManyToOne
    @JoinColumn(name = "id_imovel")
    private Imovel imovel;

    @Column(name = "tipo_manutencoes")
    private String tipoManutencoes;

    @Column(name = "data_solicitacao")
    private LocalDate dataSolicitacao;

    @Column(name = "data_inicio_execucao")
    private LocalDate dataInicioExecucao;

    @Column(name = "data_finalizacao_execucao")
    private LocalDate dataFinalizacaoExecucao;


    @Column(name = "descricao", length = 1000)
    private String descricao;

    @Column(name = "valor_orcado", precision = 15, scale = 2)
    private BigDecimal valorOrcado;

    @Column(name = "valor_gasto", precision = 15, scale = 2)
    private BigDecimal valorGasto;

    @Column(name = "nome_fornecedor", length = 1000)
    private String nomeFornecedor;

    @Column(name = "status")
    private String status;

    @Column(name = "responsavel")
    private String responsavel;

    public String getTipo() {
        return "";
    }
}
