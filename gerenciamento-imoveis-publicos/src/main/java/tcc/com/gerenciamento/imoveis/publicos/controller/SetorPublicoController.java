package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tcc.com.gerenciamento.imoveis.publicos.dto.setorpublico.SalvarSetorPublicoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.setorpublico.SetorPublicoDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.SetorPublicoService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/setorpublico")
public class SetorPublicoController {

    private final SetorPublicoService service;

    @GetMapping("/{id}")
    public ResponseEntity<SetorPublicoDTO> getSetorPublico(@PathVariable Long id) {
        return ResponseEntity.ok().body(service.getSetorPublico(id));
    }

    @GetMapping("/lista-completa")
    public ResponseEntity<List<SetorPublicoDTO>> getTodosSetoresPublicos() {
        return ResponseEntity.ok().body(service.getTodosSetoresPublicos());
    }

    @GetMapping("/lista")
    public ResponseEntity<Page<SetorPublicoDTO>> getListaDeSetorPublico(@RequestParam(name = "search") String search, Pageable pageable) {
        return ResponseEntity.ok().body(service.getListaPaginadaSetorPublico(search, pageable));
    }

    @PostMapping("/salvar")
    public ResponseEntity<SalvarSetorPublicoDTO> salvarSetorPublico(@RequestBody SalvarSetorPublicoDTO data) {
        SalvarSetorPublicoDTO setorCriado = service.salvarSetorPublico(data);
        return ResponseEntity.ok().body(setorCriado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarSetorPublico(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
