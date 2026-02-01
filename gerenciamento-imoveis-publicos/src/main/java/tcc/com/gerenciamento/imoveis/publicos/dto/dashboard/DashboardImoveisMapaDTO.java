package tcc.com.gerenciamento.imoveis.publicos.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardImoveisMapaDTO {
    private Long id;
    private String codigo;
    private String endereco;
    private String situacao;
    private Double latitude;
    private String longitude;

    public DashboardImoveisMapaDTO(Imovel imovel) {
        this.id = imovel.getId();
        this.codigo = imovel.getCodigoImovel();
        this.endereco = imovel.getEndereco();
        this.situacao = imovel.getSituacao();
        this.latitude = imovel.getLatitude() != null ? Double.parseDouble(imovel.getLatitude()) : null;
        this.longitude = imovel.getLongitude();
    }
}
