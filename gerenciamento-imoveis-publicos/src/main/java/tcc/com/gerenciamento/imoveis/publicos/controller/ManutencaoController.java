package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tcc.com.gerenciamento.imoveis.publicos.dto.manutencao.ManutencaoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.manutencao.SalvarManutencaoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.manutencao.ManutencaoDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.ManutencaoService;

@RestController
@RequestMapping("/manutencao")
@RequiredArgsConstructor
public class ManutencaoController {

    private final ManutencaoService service;

    @GetMapping("/{id}")
    public ResponseEntity<ManutencaoDTO> getManutencao(@PathVariable Long id) {
        ManutencaoDTO dto = service.getManutencao(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/lista")
    public ResponseEntity<Page<ManutencaoDTO>> getListaDeManutencoes(
            @RequestParam(required = false) String filtroCodigoImovel,
            @RequestParam(required = false) String filtroTipoManutencao,
            @RequestParam(required = false) String filtroResponsavel,
            @RequestParam(required = false) String filtroStatus,
            @RequestParam(required = false) Long filtroIdAprovador,
            Pageable pageable) {

        ManutencaoFiltroDTO filtro = ManutencaoFiltroDTO.builder()
                .filtroTipoManutencao(filtroTipoManutencao)
                .filtroStatus(filtroStatus)
                .filtroResponsavel(filtroResponsavel)
                .filtroCodigoImovel(filtroCodigoImovel)
                .filtroIdAprovador(filtroIdAprovador)
                .build();

        return ResponseEntity.ok(service.getListaDeManutencoes(filtro, pageable));
    }

    @PostMapping("/salvar")
    public ResponseEntity<SalvarManutencaoDTO> salvarManutencao(@RequestBody SalvarManutencaoDTO data) {
        SalvarManutencaoDTO salvo = service.salvarManutencao(data);
        return ResponseEntity.ok(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarManutencao(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Void> alterarStatus(@PathVariable Long id, @RequestParam String status) {
        service.alterarStatus(id, status);
        return ResponseEntity.ok().build();
    }
}
