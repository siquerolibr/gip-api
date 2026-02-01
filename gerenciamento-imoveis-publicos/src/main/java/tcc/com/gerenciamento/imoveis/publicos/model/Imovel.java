package tcc.com.gerenciamento.imoveis.publicos.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "imovel")
public class Imovel {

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
    @JoinColumn(name = "id_setor_publico")
    private SetorPublico setorPublico;

    @Column(name = "codigo_imovel")
    private String codigoImovel;

    @Column(name = "endereco")
    private String endereco;

    @Column(name = "bairro")
    private String bairro;

    @Column(name = "cidade")
    private String cidade;

    @Column(name = "estado")
    private String estado;

    @Column(name = "cep")
    private String cep;

    @Column(name = "latitude")
    private String latitude;

    @Column(name = "longitude")
    private String longitude;

    @Column(name = "tipo_uso")
    private String tipoUso;

    @Column(name = "area_total")
    private BigDecimal areaTotal;

    @Column(name = "area_construida")
    private BigDecimal areaConstruida;

    @Column(name = "setor_publico")
    private String setorPublicoTexto;

    private String situacao;

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;

    @Column(name = "data_atualizacao")
    private LocalDate dataAtualizacao;

    @Column(name = "nome_proprietario")
    private String nomeProprietario;

    @Column(name = "cpf_cnpj")
    private String cpfCnpj;

    @Column(name = "telefone")
    private String telefone;

    @Column(name = "data_inicio_ocupacao")
    private LocalDate dataInicioOcupacao;

    @Column(name = "data_termino_ocupacao")
    private LocalDate dataTerminoOcupacao;

    @Column(name = "valor_aluguel")
    private BigDecimal valorAluguel;
}
