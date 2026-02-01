package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tcc.com.gerenciamento.imoveis.publicos.dto.HistoricoMovimentacaoAtivoRequest;
import tcc.com.gerenciamento.imoveis.publicos.dto.HistoricoMovimentacaoAtivoDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.HistoricoMovimentacaoAtivoService;

import java.util.List;

@RestController
@RequestMapping("/historico-movimentacoes")
@RequiredArgsConstructor
public class HistoricoMovimentacaoAtivoController {

    private final HistoricoMovimentacaoAtivoService historicoService;

    @GetMapping
    public ResponseEntity<List<HistoricoMovimentacaoAtivoDTO>> listarTodos() {
        return ResponseEntity.ok(historicoService.listarTodos());
    }
    
    @GetMapping("/por-ativo/{idAtivo}")
    public ResponseEntity<List<HistoricoMovimentacaoAtivoDTO>> buscarPorAtivo(@PathVariable Long idAtivo) {
        return ResponseEntity.ok(historicoService.buscarPorAtivo(idAtivo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoricoMovimentacaoAtivoDTO> buscarPorId(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(historicoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<HistoricoMovimentacaoAtivoDTO> salvar(
            @RequestBody HistoricoMovimentacaoAtivoRequest request) throws Exception {
        HistoricoMovimentacaoAtivoDTO response = historicoService.salvar(request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistoricoMovimentacaoAtivoDTO> atualizar(
            @PathVariable Long id,
            @RequestBody HistoricoMovimentacaoAtivoRequest request) throws Exception {
        return ResponseEntity.ok(historicoService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) throws Exception {
        historicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
