package tcc.com.gerenciamento.imoveis.publicos.dto.imovel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalvarImovelDTO {

    private Long id;
    private Long idSetorPublico;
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
    private String nomeProprietario;
    private String cpfCnpj;
    private String telefone;
    private LocalDate dataInicioOcupacao;
    private LocalDate dataTerminoOcupacao;
    private BigDecimal valorAluguel;

    public SalvarImovelDTO(Imovel imovel) {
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
        this.nomeProprietario = imovel.getNomeProprietario();
        this.cpfCnpj = imovel.getCpfCnpj();
        this.telefone = imovel.getTelefone();
        this.dataInicioOcupacao = imovel.getDataInicioOcupacao();
        this.dataTerminoOcupacao = imovel.getDataTerminoOcupacao();
        this.valorAluguel = imovel.getValorAluguel();
    }

    public Imovel toModel() {
        Imovel imovel = new Imovel();
        imovel.setId(this.id);
        imovel.setCodigoImovel(this.codigoImovel);
        imovel.setEndereco(this.endereco);
        imovel.setBairro(this.bairro);
        imovel.setCidade(this.cidade);
        imovel.setEstado(this.estado);
        imovel.setCep(this.cep);
        imovel.setLatitude(this.latitude);
        imovel.setLongitude(this.longitude);
        imovel.setTipoUso(this.tipoUso);
        imovel.setAreaTotal(this.areaTotal);
        imovel.setAreaConstruida(this.areaConstruida);
        imovel.setSetorPublicoTexto(this.setorPublicoTexto);
        imovel.setSituacao(this.situacao);
        imovel.setDataCadastro(this.dataCadastro);
        imovel.setDataAtualizacao(this.dataAtualizacao);
        imovel.setNomeProprietario(this.nomeProprietario);
        imovel.setCpfCnpj(this.cpfCnpj);
        imovel.setTelefone(this.telefone);
        imovel.setDataInicioOcupacao(this.dataInicioOcupacao);
        imovel.setDataTerminoOcupacao(this.dataTerminoOcupacao);
        imovel.setValorAluguel(this.valorAluguel);
        return imovel;
    }
}
