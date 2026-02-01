package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tcc.com.gerenciamento.imoveis.publicos.service.RelatorioService;

@RestController
@RequestMapping("/relatorio")
@RequiredArgsConstructor
public class RelatorioController {

    private final RelatorioService relatorioService;

    @GetMapping("/gastos")
    public ResponseEntity<String> gerarRelatorioGastos(
            @RequestParam(required = false) Long idImovel,
            @RequestParam(required = false) Long idSetorPublico) {
        String base64Pdf = relatorioService.gerarRelatorioGastos(idImovel, idSetorPublico);
        return ResponseEntity.ok(base64Pdf);
    }

    @GetMapping("/ativos/{idImovel}")
    public ResponseEntity<String> gerarRelatorioAtivosPorImovel(@PathVariable Long idImovel) {
        String base64Pdf = relatorioService.gerarRelatorioAtivosPorImovel(idImovel);
        return ResponseEntity.ok(base64Pdf);
    }
}
