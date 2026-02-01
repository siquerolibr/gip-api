package tcc.com.gerenciamento.imoveis.publicos.dto.contrato;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Contrato;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalvarContratoDTO {

    private Long id;
    
    @NotBlank(message = "O campo criadoPor é obrigatório")
    private String criadoPor;
    
    private LocalDateTime dtHrCriado;
    
    @NotBlank(message = "O campo atualizadoPor é obrigatório")
    private String atualizadoPor;
    
    private LocalDateTime dtHrAtualizado;
    
    @NotNull(message = "O campo idImovel é obrigatório")
    private Long idImovel;
    
    @NotBlank(message = "O campo tipoContrato é obrigatório")
    private String tipoContrato;
    
    @NotBlank(message = "O campo contratante é obrigatório")
    @Size(max = 200, message = "O contratante deve ter no máximo 200 caracteres")
    private String contratante;
    
    @NotBlank(message = "O campo CPF/CNPJ é obrigatório")
    private String cpfCnpj;
    
    @NotBlank(message = "O campo telefone é obrigatório")

    private String telefone;
    
    @NotNull(message = "O campo dataInicio é obrigatório")
    private LocalDate dataInicio;
    
    @NotNull(message = "O campo dataTermino é obrigatório")
    private LocalDate dataTermino;
    
    @NotNull(message = "O campo valorMensal é obrigatório")
    private BigDecimal valorMensal;
    
    @NotBlank(message = "O campo status é obrigatório")
    private String status;
    
    @Size(max = 1000, message = "As observações devem ter no máximo 1000 caracteres")
    private String observacoes;

    public SalvarContratoDTO(Contrato contrato) {
        this.id = contrato.getId();
        this.criadoPor = contrato.getCriadoPor();
        this.dtHrCriado = contrato.getDtHrCriado();
        this.atualizadoPor = contrato.getAtualizadoPor() != null ? contrato.getAtualizadoPor() : contrato.getCriadoPor();
        this.dtHrAtualizado = contrato.getDtHrAtualizado();
        this.idImovel = contrato.getImovel() != null ? contrato.getImovel().getId() : null;
        this.tipoContrato = contrato.getTipoContrato();
        this.contratante = contrato.getContratante();
        this.cpfCnpj = contrato.getCpfCnpj();
        this.telefone = contrato.getTelefone();
        this.dataInicio = contrato.getDataInicio();
        this.dataTermino = contrato.getDataTermino();
        this.valorMensal = contrato.getValorMensal();
        this.status = contrato.getStatus();
        this.observacoes = contrato.getObservacoes();
    }

    public Contrato toModel() {
        Contrato contrato = new Contrato();
        contrato.setId(this.id);
        contrato.setCriadoPor(this.criadoPor);
        contrato.setDtHrCriado(this.dtHrCriado);
        contrato.setAtualizadoPor(this.atualizadoPor);
        contrato.setDtHrAtualizado(this.dtHrAtualizado);
            contrato.setImovel(contrato.getImovel());
        contrato.setTipoContrato(this.tipoContrato);
        contrato.setTelefone(this.telefone);
        contrato.setCpfCnpj(this.cpfCnpj);
        contrato.setContratante(this.contratante);
        contrato.setDataInicio(this.dataInicio);
        contrato.setDataTermino(this.dataTermino);
        contrato.setValorMensal(this.valorMensal);
        contrato.setStatus(this.status);
        contrato.setObservacoes(this.observacoes);
        return contrato;
    }
}
