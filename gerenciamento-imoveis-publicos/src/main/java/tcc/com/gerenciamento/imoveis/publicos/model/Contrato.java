package tcc.com.gerenciamento.imoveis.publicos.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "contrato")
public class Contrato {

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

    @Column(name = "tipo_contrato")
    private String tipoContrato;

    @Column(name = "contratante")
    private String contratante;

    @Column(name = "cpf_cnpj")
    private String cpfCnpj;

    @Column(name = "telefone")
    private String telefone;

    @Column(name = "data_inicio")
    private LocalDate dataInicio;

    @Column(name = "data_termino")
    private LocalDate dataTermino;

    @Column(name = "valor_mensal")
    private BigDecimal valorMensal;

    @Column(name = "status")
    private String status;

    @Column(name = "observacoes", length = 1000)
    private String observacoes;

    @PrePersist
    protected void onCreate() {
        this.dtHrCriado = LocalDateTime.now();
        if (this.criadoPor == null) {
            this.criadoPor = "SISTEMA";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.dtHrAtualizado = LocalDateTime.now();
        if (this.atualizadoPor == null) {
            this.atualizadoPor = "SISTEMA";
        }
    }
}
