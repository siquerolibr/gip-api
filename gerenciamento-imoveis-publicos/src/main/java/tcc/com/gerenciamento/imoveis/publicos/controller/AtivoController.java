package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tcc.com.gerenciamento.imoveis.publicos.dto.ativo.AtivoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.ativo.SalvarAtivoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.ativo.AtivoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.AtivoService;

@RestController
@RequestMapping("/ativo")
@RequiredArgsConstructor
public class AtivoController {

    private final AtivoService service;

    @GetMapping("/{id}")
    public ResponseEntity<AtivoDTO> getAtivo(@PathVariable Long id) {
        AtivoDTO dto = service.getAtivoDTO(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/lista")
    public ResponseEntity<Page<AtivoDTO>> getListaDeAtivos(
            @RequestParam(required = false) Long idImovel,
            @RequestParam(required = false) String codigoPatrimonio,
            @RequestParam(required = false) String descricao,
            @RequestParam(required = false) String estadoConservacao,
            @RequestParam(required = false) String localizacaoAtual,
            Pageable pageable) {

        AtivoFiltroDTO filtro = AtivoFiltroDTO.builder()
                .idImovel(idImovel)
                .codigoPatrimonio(codigoPatrimonio)
                .descricao(descricao)
                .estadoConservacao(estadoConservacao)
                .localizacaoAtual(localizacaoAtual)
                .build();

        return ResponseEntity.ok(service.getListaDeAtivos(filtro, pageable));
    }

    @PostMapping("/salvar")
    public ResponseEntity<SalvarAtivoDTO> salvarAtivo(@RequestBody SalvarAtivoDTO data) throws Exception {
        SalvarAtivoDTO salvo = service.salvarAtivo(data);
        return ResponseEntity.ok(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAtivo(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
