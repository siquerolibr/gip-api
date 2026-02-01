package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tcc.com.gerenciamento.imoveis.publicos.dto.imovel.ImovelFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.imovel.SalvarImovelDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.imovel.ImovelDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.ImovelService;

import java.util.List;

@RestController
@RequestMapping("/imovel")
@RequiredArgsConstructor
public class ImovelController {

    private final ImovelService service;

    @GetMapping("/{id}")
    public ResponseEntity<ImovelDTO> getImovel(@PathVariable Long id) {
        ImovelDTO dto = service.getImovel(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/lista-completa")
    public ResponseEntity<List<ImovelDTO>> getListaImoveisCompleta() {
        return ResponseEntity.ok(service.getListaDeImoveisCompleta());
    }

    @GetMapping("/lista")
    public ResponseEntity<Page<ImovelDTO>> getListaDeImoveis(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String filtroCodigoImovel,
            @RequestParam(required = false) String filtroEndereco,
            @RequestParam(required = false) String filtroProprietario,
            @RequestParam(required = false) String filtroSituacao,
            @RequestParam(required = false) String filtroTipoUso,
            @RequestParam(required = false) Long filtroSetorPublico,
            Pageable pageable) {

        ImovelFiltroDTO filtro = ImovelFiltroDTO.builder()
                .search(search)
                .filtroCodigoImovel(filtroCodigoImovel)
                .filtroEndereco(filtroEndereco)
                .filtroProprietario(filtroProprietario)
                .filtroSituacao(filtroSituacao)
                .filtroTipoUso(filtroTipoUso)
                .filtroSetorPublico(filtroSetorPublico)
                .build();

        return ResponseEntity.ok(service.getListaDeImoveis(filtro, pageable));
    }

    @PostMapping("/salvar")
    public ResponseEntity<SalvarImovelDTO> salvarImovel(@RequestBody SalvarImovelDTO data) {
        SalvarImovelDTO salvo = service.salvarImovel(data);
        return ResponseEntity.ok(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarImovel(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
