package tcc.com.gerenciamento.imoveis.publicos.dto.documento;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tcc.com.gerenciamento.imoveis.publicos.model.Documento;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalvarDocumentoDTO {

    private Long id;
    private String criadoPor;
    private LocalDateTime dtHrCriado;
    private String atualizadoPor;
    private LocalDateTime dtHrAtualizado;
    private Long idTabela;
    private String nomeTabela;
    private String tipoDocumento;
    private String nomeArquivo;
    private String caminhoArquivo;
    private LocalDate dataEmissao;
    private LocalDate dataValidade;
    private String observacoes;
    private String base64File;
    private String nomeOriginal;
    private String extensao;

    public SalvarDocumentoDTO(Documento documento) {
        this.id = documento.getId();
        this.idTabela = documento.getIdTabela();
        this.nomeTabela = documento.getNomeTabela();
        this.tipoDocumento = documento.getTipoDocumento();
        this.nomeArquivo = documento.getNomeArquivo();
        this.caminhoArquivo = documento.getCaminhoArquivo();
        this.dataEmissao = documento.getDataEmissao();
        this.dataValidade = documento.getDataValidade();
        this.observacoes = documento.getObservacoes();
        this.extensao = documento.getExtensao();
    }

    public Documento toModel() {
        Documento doc = new Documento();
        doc.setId(this.id);
        doc.setIdTabela(this.idTabela);
        doc.setNomeTabela(this.nomeTabela);
        doc.setTipoDocumento(this.tipoDocumento);
        doc.setNomeArquivo(this.nomeArquivo);
        doc.setCaminhoArquivo(this.caminhoArquivo);
        doc.setDataEmissao(this.dataEmissao);
        doc.setDataValidade(this.dataValidade);
        doc.setObservacoes(this.observacoes);
        doc.setExtensao(extensao);
        return doc;
    }
}
