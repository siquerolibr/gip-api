package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.SalvarContratoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.ContratoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.ContratoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.ContratoService;

import java.time.LocalDate;

@RestController
@RequestMapping("/contrato")
@RequiredArgsConstructor
public class ContratoController {

    private final ContratoService service;

    @GetMapping("/{id}")
    public ResponseEntity<ContratoDTO> getContrato(@PathVariable Long id) {
        ContratoDTO dto = service.getContrato(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/lista")
    public ResponseEntity<Page<ContratoDTO>> getListaDeContratos(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String filtroTipoContrato,
            @RequestParam(required = false) Integer filtroNumero,
            @RequestParam(required = false) Long filtroIdImovel,
            @RequestParam(required = false) String filtroContratante,
            @RequestParam(required = false) String filtroDataInicio,
            @RequestParam(required = false) String filtroDataTermino,
            @RequestParam(required = false) String filtroStatus,
            @RequestParam(required = false) String filtroNomeProprietario,
            Pageable pageable) {

        ContratoFiltroDTO filtro = ContratoFiltroDTO.builder()
                .filtroTipoContrato(filtroTipoContrato)
                .filtroIdImovel(filtroIdImovel)
                .filtroContratante(filtroContratante)
                .filtroStatus(filtroStatus)
                .filtroDataInicio(filtroDataInicio)
                .filtroDataTermino(filtroDataTermino)
                .filtroNomeProprietario(filtroNomeProprietario)
                .build();

        if (filtroNumero != null) {
            filtro.setDataDeCorte(LocalDate.now().plusDays(filtroNumero.longValue()).toString());
        }

        return ResponseEntity.ok(service.getListaDeContratos(filtro, pageable));
    }

    @PostMapping("/salvar")
    public ResponseEntity<SalvarContratoDTO> salvarContrato(@RequestBody SalvarContratoDTO data) {
        SalvarContratoDTO salvo = service.salvarContrato(data);
        return ResponseEntity.ok(salvo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarContrato(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
