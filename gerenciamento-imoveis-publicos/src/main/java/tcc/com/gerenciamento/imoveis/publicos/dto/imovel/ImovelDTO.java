package tcc.com.gerenciamento.imoveis.publicos.dto.imovel;

import lombok.Data;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ImovelDTO {

    private Long id;
    private String codigoImovel;
    private String endereco;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    private String latitude;
    private String longitude;
    private String tipoUso;
    private BigDecimal areaTotal;
    private BigDecimal areaConstruida;
    private String setorPublicoTexto;
    private String situacao;
    private LocalDate dataCadastro;
    private LocalDate dataAtualizacao;
    private String criadoPor;
    private LocalDateTime dtHrCriado;
    private String atualizadoPor;
    private LocalDateTime dtHrAtualizado;
    private Long idSetorPublico;
    private String nomeSetorPublico;
    private String nomeProprietario;
    private String cpfCnpj;
    private String telefone;
    private LocalDate dataInicioOcupacao;
    private LocalDate dataTerminoOcupacao;
    private BigDecimal valorAluguel;

    public ImovelDTO(Imovel imovel) {
        this.id = imovel.getId();
        this.idSetorPublico = imovel.getSetorPublico().getId();
        this.codigoImovel = imovel.getCodigoImovel();
        this.endereco = imovel.getEndereco();
        this.bairro = imovel.getBairro();
        this.cidade = imovel.getCidade();
        this.estado = imovel.getEstado();
        this.cep = imovel.getCep();
        this.latitude = imovel.getLatitude();
        this.longitude = imovel.getLongitude();
        this.tipoUso = imovel.getTipoUso();
        this.areaTotal = imovel.getAreaTotal();
        this.areaConstruida = imovel.getAreaConstruida();
        this.setorPublicoTexto = imovel.getSetorPublicoTexto();
        this.situacao = imovel.getSituacao();
        this.dataCadastro = imovel.getDataCadastro();
        this.dataAtualizacao = imovel.getDataAtualizacao();
        this.criadoPor = imovel.getCriadoPor();
        this.dtHrCriado = imovel.getDtHrCriado();
        this.atualizadoPor = imovel.getAtualizadoPor();
        this.dtHrAtualizado = imovel.getDtHrAtualizado();
        this.nomeProprietario = imovel.getNomeProprietario();
        this.cpfCnpj = imovel.getCpfCnpj();
        this.telefone = imovel.getTelefone();
        this.dataInicioOcupacao = imovel.getDataInicioOcupacao();
        this.dataTerminoOcupacao = imovel.getDataTerminoOcupacao();
        this.idSetorPublico = imovel.getSetorPublico() != null ? imovel.getSetorPublico().getId() : null;
        this.nomeSetorPublico = imovel.getSetorPublico() != null ? imovel.getSetorPublico().getNome() : null;
        this.valorAluguel = imovel.getValorAluguel();
    }
}