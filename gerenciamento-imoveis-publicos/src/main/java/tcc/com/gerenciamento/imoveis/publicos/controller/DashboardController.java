package tcc.com.gerenciamento.imoveis.publicos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tcc.com.gerenciamento.imoveis.publicos.dto.dashboard.DashboardMetricsDTO;
import tcc.com.gerenciamento.imoveis.publicos.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping("/metrics")
    public ResponseEntity<DashboardMetricsDTO> getMetrics(
            @RequestParam(required = false) Long idSetorPublico,
            @RequestParam(required = false) String statusContrato,
            @RequestParam(required = false) String tipoContrato,
            @RequestParam(required = false) String statusManutencao) {

        DashboardMetricsDTO metrics = service.getMetrics(idSetorPublico, statusContrato, tipoContrato,
                statusManutencao);
        return ResponseEntity.ok(metrics);
    }
}
