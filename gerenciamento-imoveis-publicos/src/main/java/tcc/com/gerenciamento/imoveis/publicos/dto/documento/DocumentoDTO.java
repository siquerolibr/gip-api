package tcc.com.gerenciamento.imoveis.publicos.dto.documento;

import lombok.Data;
import tcc.com.gerenciamento.imoveis.publicos.model.Documento;

import java.time.LocalDate;

@Data
public class DocumentoDTO {

    private Long id;
    private String titulo;
    private Long idTabela;
    private String nomeTabela;
    private String tipoDocumento;
    private String nomeArquivo;
    private String caminhoArquivo;
    private LocalDate dataEmissao;
    private LocalDate dataValidade;
    private String observacoes;
    private String extensao;

    public DocumentoDTO(Documento documento) {
        this.id = documento.getId();
        this.titulo = documento.getTitulo();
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
}

