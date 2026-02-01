package tcc.com.gerenciamento.imoveis.publicos.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "documentos")
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "criado_por", length = 100)
    private String criadoPor;

    @CreationTimestamp
    @Column(name = "dt_hr_criado")
    private LocalDateTime dataHoraCriado;

    @Column(name = "atualizado_por", length = 100)
    private String atualizadoPor;

    @UpdateTimestamp
    @Column(name = "dt_hr_atualizado")
    private LocalDateTime dataHoraAtualizado;

    @Column(name = "id_tabela")
    private Long idTabela;

    @Column(name = "nm_tabela", length = 100)
    private String nomeTabela;

    @Column(name = "tipo_documento", length = 100, nullable = false)
    private String tipoDocumento;

    @Column(name = "nome_arquivo", length = 200, nullable = false)
    private String nomeArquivo;
    
    @Column(name = "extensao", length = 200, nullable = false)
    private String extensao;

    @Column(name = "caminho_arquivo", length = 500, nullable = false)
    private String caminhoArquivo;

    @Column(name = "data_emissao")
    private LocalDate dataEmissao;

    @Column(name = "data_validade")
    private LocalDate dataValidade;

    @Column(name = "observacoes", length = 1000)
    private String observacoes;

    public String getTitulo() {
        return this.nomeArquivo;
    }
}
