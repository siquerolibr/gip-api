package tcc.com.gerenciamento.imoveis.publicos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.ContratoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.SalvarContratoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.ContratoDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Contrato;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.repository.ContratoRepository;

import java.time.LocalDate;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContratoService {

    private final ContratoRepository repository;
    private final ImovelService imovelService;

    @Scheduled(cron = "0 0 * * * *")
    public void validarContratosVencidos() {
        log.info("Validando contratos vencidos");
        repository.buscarContratosVencidos()
                .forEach(c -> atualizarStatus(c.getStatus(), c.getId()));
    }

    public ContratoDTO getContrato(Long id) {
        return repository.findById(id)
                .map(ContratoDTO::new)
                .orElseThrow(() ->
                        new IllegalArgumentException("Contrato não encontrado com o ID: " + id));
    }

    public Page<ContratoDTO> getListaDeContratos(ContratoFiltroDTO contratoFiltroDTO, Pageable pageable) {
        return repository.filtrarContratos(contratoFiltroDTO, pageable).map(ContratoDTO::new);
    }

    public SalvarContratoDTO salvarContrato(SalvarContratoDTO data) {
        validarRequisitosAoSalvarContrato(data);

        Imovel imovelParaSalvar = imovelService.getImovelModel(data.getIdImovel());

        Contrato contrato = data.toModel();
        contrato.setImovel(imovelParaSalvar);
        contrato = repository.save(contrato);
        atualizarStatus(contrato.getStatus(), contrato.getId());


        return new SalvarContratoDTO(contrato);
    }

    public void delete(Long id) {
        Contrato contrato = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Contrato não encontrado com o ID: " + id));
        repository.delete(contrato);
    }

    private void validarRequisitosAoSalvarContrato(SalvarContratoDTO data) {
        if (Objects.nonNull(data.getId())) {
            boolean existe = repository.existsById(data.getId());
            if (!existe) {
                throw new IllegalArgumentException("Contrato não encontrado com o ID: " + data.getId());
            }
        }
    }

    public void atualizarStatus(String status, Long id) {
        log.info("Atualizando status do contrato com ID: {} para {}", id, status);
        Contrato contrato = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Contrato não encontrado com o ID: " + id));
        contrato.setStatus(status);

        if(contrato.getStatus().equals("Ativo") && contrato.getDataTermino().isBefore(LocalDate.now()))
            contrato.setStatus("Vencido");

        if(contrato.getStatus().equals("Vencido") && contrato.getDataTermino().isAfter(LocalDate.now().minusDays(1)))
            contrato.setStatus("Ativo");

        repository.save(contrato);
    }
}
