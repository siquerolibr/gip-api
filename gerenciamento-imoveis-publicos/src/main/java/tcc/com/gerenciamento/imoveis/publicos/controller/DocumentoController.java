package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tcc.com.gerenciamento.imoveis.publicos.dto.documento.SalvarDocumentoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.documento.DocumentoDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.DocumentoService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/documento")
@RequiredArgsConstructor
public class DocumentoController {

    private final DocumentoService service;

    @GetMapping("/{id}")
    public ResponseEntity<DocumentoDTO> getDocumento(@PathVariable Long id) {
        DocumentoDTO dto = service.getDocumento(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/lista")
    public ResponseEntity<Page<DocumentoDTO>> getListaDeDocumentos(
            @RequestParam(name = "search") String search,
            Pageable pageable) {
        return ResponseEntity.ok(service.getListaDeDocumentos(search, pageable));
    }
    
    @GetMapping("/por-tabela")
    public ResponseEntity<List<DocumentoDTO>> getDocumentosPorTabela(
            @RequestParam(name = "idTabela") Long idTabela,
            @RequestParam(name = "nmTabela") String nmTabela) {
        List<DocumentoDTO> documentos = service.getDocumentosPorTabela(idTabela, nmTabela);
        return ResponseEntity.ok(documentos);
    }

    @PostMapping("/salvar")
    public ResponseEntity<SalvarDocumentoDTO> salvarDocumento(@RequestBody SalvarDocumentoDTO data) throws IOException {
        SalvarDocumentoDTO salvo = service.salvarDocumento(data);
        return ResponseEntity.ok(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDocumento(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<String> baixar(@PathVariable Long id) throws IOException {
        return ResponseEntity.ok().body(service.baixar(id));
    }
}
