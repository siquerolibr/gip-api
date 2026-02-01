package tcc.com.gerenciamento.imoveis.publicos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tcc.com.gerenciamento.imoveis.publicos.dto.dashboard.DashboardImoveisMapaDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.dashboard.DashboardMetricsDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Contrato;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.model.Manutencao;
import tcc.com.gerenciamento.imoveis.publicos.repository.ContratoRepository;
import tcc.com.gerenciamento.imoveis.publicos.repository.ImovelRepository;
import tcc.com.gerenciamento.imoveis.publicos.repository.ManutencaoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ImovelRepository imovelRepository;
    private final ManutencaoRepository manutencaoRepository;
    private final ContratoRepository contratoRepository;

    public DashboardMetricsDTO getMetrics(Long idSetorPublico,
            String statusContrato,
            String tipoContrato,
            String statusManutencao) {

        List<Imovel> imoveis = imovelRepository.findAll();

        if (idSetorPublico != null) {
            imoveis = imoveis.stream()
                    .filter(i -> i.getSetorPublico() != null && i.getSetorPublico().getId().equals(idSetorPublico))
                    .collect(Collectors.toList());
        }

        List<Long> currentImovelIds = imoveis.stream().map(Imovel::getId).collect(Collectors.toList());

        List<Contrato> contratosAll = contratoRepository.findAll().stream()
                .filter(c -> c.getImovel() != null && currentImovelIds.contains(c.getImovel().getId()))
                .collect(Collectors.toList());

        List<Manutencao> manutencoesAll = manutencaoRepository.findAll().stream()
                .filter(m -> m.getImovel() != null && currentImovelIds.contains(m.getImovel().getId()))
                .collect(Collectors.toList());

        // Identificamos o contrato mais recente de cada imóvel (por dataInicio)
        java.util.Map<Long, Contrato> contratoMaisRecentePorImovel = contratosAll.stream()
                .filter(c -> c.getDataInicio() != null)
                .collect(Collectors.toMap(
                        c -> c.getImovel().getId(),
                        c -> c,
                        (c1, c2) -> c1.getDataInicio().isAfter(c2.getDataInicio()) ? c1 : c2));

        // Se houver filtro de contrato (status ou tipo), restringimos os imoveis pelo
        // contrato mais RECENTE
        if (statusContrato != null || tipoContrato != null) {
            java.util.Set<Long> imovelIdsQueAtendemFiltro = contratoMaisRecentePorImovel.entrySet().stream()
                    .filter(entry -> {
                        Contrato c = entry.getValue();
                        return (statusContrato == null || statusContrato.equalsIgnoreCase(c.getStatus())) &&
                                (tipoContrato == null || tipoContrato.equalsIgnoreCase(c.getTipoContrato()));
                    })
                    .map(java.util.Map.Entry::getKey)
                    .collect(Collectors.toSet());

            imoveis = imoveis.stream()
                    .filter(i -> imovelIdsQueAtendemFiltro.contains(i.getId()))
                    .collect(Collectors.toList());
        }

        // Se houver filtro de manutenção, restringimos ainda mais os imoveis
        if (statusManutencao != null) {
            java.util.Set<Long> imovelIdsComManutencao = manutencoesAll.stream()
                    .filter(m -> statusManutencao.equalsIgnoreCase(m.getStatus()))
                    .map(m -> m.getImovel().getId())
                    .collect(Collectors.toSet());

            imoveis = imoveis.stream()
                    .filter(i -> imovelIdsComManutencao.contains(i.getId()))
                    .collect(Collectors.toList());
        }

        List<Long> finalImovelIds = imoveis.stream().map(Imovel::getId).collect(Collectors.toList());

        // Calculate metrics based on the final property list
        long totalImoveisSize = imoveis.size();

        long manutencoesFilteredCount = manutencoesAll.stream()
                .filter(m -> finalImovelIds.contains(m.getImovel().getId()))
                .filter(m -> statusManutencao == null || statusManutencao.equalsIgnoreCase(m.getStatus()))
                .count();

        // Contratos ativos: contamos apenas os que estão na lista filtrada de imóveis E
        // atendem aos critérios no contrato MAIS RECENTE
        long contratosFilteredCount = contratoMaisRecentePorImovel.entrySet().stream()
                .filter(entry -> finalImovelIds.contains(entry.getKey()))
                .filter(entry -> {
                    Contrato c = entry.getValue();
                    return (statusContrato == null || statusContrato.equalsIgnoreCase(c.getStatus())) &&
                            (tipoContrato == null || tipoContrato.equalsIgnoreCase(c.getTipoContrato()));
                })
                .count();

        BigDecimal gastosManutencao = manutencoesAll.stream()
                .filter(m -> finalImovelIds.contains(m.getImovel().getId()))
                .filter(m -> statusManutencao == null || statusManutencao.equalsIgnoreCase(m.getStatus()))
                .map(m -> m.getValorGasto() != null ? m.getValorGasto() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<DashboardImoveisMapaDTO> imoveisMapa = imoveis.stream()
                .map(DashboardImoveisMapaDTO::new)
                .collect(Collectors.toList());

        return DashboardMetricsDTO.builder()
                .totalImoveis(totalImoveisSize)
                .manutencoesAndamento(manutencoesFilteredCount)
                .contratosAtivos(contratosFilteredCount)
                .gastosManutencao(gastosManutencao)
                .imoveisMapa(imoveisMapa)
                .build();
    }
}
