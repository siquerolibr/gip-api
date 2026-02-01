package tcc.com.gerenciamento.imoveis.publicos.model;

import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "HISTORICO_MOVI_ATIVO")
public class HistoricoMovimentacaoAtivo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;
    
    @Column(name = "CRIADO_POR", length = 100)
    private String criadoPor;
    
    @Column(name = "DT_HR_CRIADO")
    private LocalDateTime dataHoraCriado;
    
    @Column(name = "ATUALIZADO_POR", length = 100)
    private String atualizadoPor;
    
    @Column(name = "DT_HR_ATUALIZADO")
    private LocalDateTime dataHoraAtualizado;
    
    @ManyToOne
    @JoinColumn(name = "ID_ATIVO", referencedColumnName = "ID")
    private Ativo ativo;
    
    @ManyToOne
    @JoinColumn(name = "ID_IMOVEL", referencedColumnName = "ID")
    private Imovel imovel;
    
    @Column(name = "DATA_MOVIMENTACAO")
    private LocalDate dataMovimentacao;
    
    @Column(name = "DESCRICAO", length = 100)
    private String descricao;

    @PrePersist
    public void prePersist() {
        this.dataHoraCriado = LocalDateTime.now();
    }
    
    @PreUpdate
    public void preUpdate() {
        this.dataHoraAtualizado = LocalDateTime.now();
    }
}
