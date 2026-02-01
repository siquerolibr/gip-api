package tcc.com.gerenciamento.imoveis.publicos.dto.contrato;

import lombok.Data;
import tcc.com.gerenciamento.imoveis.publicos.model.Contrato;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ContratoDTO {
    private Long id;
    private String criadoPor;
    private LocalDateTime dtHrCriado;
    private String atualizadoPor;
    private LocalDateTime dtHrAtualizado;
    private Imovel imovel;
    private String tipoContrato;
    private String contratante;
    private String cpfCnpj;
    private String telefone;
    private LocalDate dataInicio;
    private LocalDate dataTermino;
    private BigDecimal valorMensal;
    private String status;
    private String observacoes;
    private Long diasRestantes;

    public ContratoDTO(Contrato contrato) {
        this.id = contrato.getId();
        this.criadoPor = contrato.getCriadoPor();
        this.dtHrCriado = contrato.getDtHrCriado();
        this.atualizadoPor = contrato.getAtualizadoPor();
        this.dtHrAtualizado = contrato.getDtHrAtualizado();
        this.imovel = contrato.getImovel();
        this.tipoContrato = contrato.getTipoContrato();
        this.contratante = contrato.getContratante();
        this.cpfCnpj = contrato.getCpfCnpj();
        this.telefone = contrato.getTelefone();
        this.dataInicio = contrato.getDataInicio();
        this.dataTermino = contrato.getDataTermino();
        this.valorMensal = contrato.getValorMensal();
        this.status = contrato.getStatus();
        this.observacoes = contrato.getObservacoes();
        
        // Calcular dias restantes para o vencimento
        if (contrato.getDataTermino() != null) {
            this.diasRestantes = java.time.temporal.ChronoUnit.DAYS.between(
                LocalDate.now(), contrato.getDataTermino()
            );
        }
    }
}
