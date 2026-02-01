package tcc.com.gerenciamento.imoveis.publicos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tcc.com.gerenciamento.imoveis.publicos.dto.documento.SalvarDocumentoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.documento.DocumentoDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Documento;
import tcc.com.gerenciamento.imoveis.publicos.repository.DocumentoRepository;
import tcc.com.gerenciamento.imoveis.publicos.utils.ArquivoUtils;

import java.io.IOException;
import java.util.Objects;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DocumentoService {

    private final DocumentoRepository repository;


    public DocumentoDTO getDocumento(Long id) {
        return repository.findById(id)
                .map(DocumentoDTO::new)
                .orElseThrow(() ->
                        new IllegalArgumentException("Documento não encontrado com o ID: " + id));
    }

    public Page<DocumentoDTO> getListaDeDocumentos(String search, Pageable pageable) {
        return repository.buscarDocumentos(search, pageable).map(DocumentoDTO::new);
    }
    
    public List<DocumentoDTO> getDocumentosPorTabela(Long idTabela, String nomeTabela) {
        if (idTabela == null || nomeTabela == null || nomeTabela.trim().isEmpty()) {
            throw new IllegalArgumentException("ID da tabela e nome da tabela são obrigatórios");
        }
        
        List<Documento> documentos = repository.findByIdTabelaAndNomeTabela(idTabela, nomeTabela);
        return documentos.stream()
                .map(DocumentoDTO::new)
                .collect(Collectors.toList());
    }

    public SalvarDocumentoDTO salvarDocumento(SalvarDocumentoDTO data) throws IOException {
        String caminho = ArquivoUtils.salvarArquivo(data.getBase64File(), data.getNomeOriginal());

        validarRequisitosAoSalvarDocumento(data);

        Documento documento = data.toModel();
        documento.setIdTabela(data.getIdTabela());
        documento.setNomeTabela(data.getNomeTabela());
        documento.setCaminhoArquivo(caminho);
        documento = repository.save(documento);

        return new SalvarDocumentoDTO(documento);
    }

    public void delete(Long id) throws IOException {
        Documento doc = repository.findById(id).get();
        ArquivoUtils.deletarArquivo(doc.getCaminhoArquivo());
        Documento documento = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Documento não encontrado com o ID: " + id));
        repository.delete(documento);
    }

    private void validarRequisitosAoSalvarDocumento(SalvarDocumentoDTO data) {
        if (Objects.nonNull(data.getId())) {
            boolean existe = repository.existsById(data.getId());
            if (!existe) {
                throw new IllegalArgumentException("Documento não encontrado com o ID: " + data.getId());
            }
        }
    }

    public String baixar(Long id) throws IOException {
        Documento doc = repository.findById(id).get();
        return ArquivoUtils.pegarArquivo(doc.getCaminhoArquivo());
    }
}
