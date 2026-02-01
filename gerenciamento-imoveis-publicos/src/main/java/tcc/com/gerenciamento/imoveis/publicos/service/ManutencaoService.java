package tcc.com.gerenciamento.imoveis.publicos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tcc.com.gerenciamento.imoveis.publicos.dto.manutencao.ManutencaoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.manutencao.SalvarManutencaoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.manutencao.ManutencaoDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.model.Manutencao;
import tcc.com.gerenciamento.imoveis.publicos.repository.ManutencaoRepository;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ManutencaoService {

    private final ManutencaoRepository repository;
    private final ImovelService imovelService;

    public ManutencaoDTO getManutencao(Long id) {
        return repository.findById(id)
                .map(ManutencaoDTO::new)
                .orElseThrow(() -> new IllegalArgumentException("Manutenção não encontrada com o ID: " + id));
    }

    public Page<ManutencaoDTO> getListaDeManutencoes(ManutencaoFiltroDTO filtro, Pageable pageable) {
        return repository.searchManutencoes(filtro, pageable)
                .map(ManutencaoDTO::new);
    }

    public SalvarManutencaoDTO salvarManutencao(SalvarManutencaoDTO data) {
        validarRequisitosAoSalvarManutencao(data);
        Imovel imovelParaSalvar = imovelService.getImovelModel(data.getIdImovel());

        Manutencao manutencao = data.toModel();
        manutencao.setImovel(imovelParaSalvar);
        manutencao = repository.save(manutencao);

        return new SalvarManutencaoDTO(manutencao);
    }

    public void delete(Long id) {
        Manutencao manutencao = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Manutenção não encontrada com o ID: " + id));
        repository.delete(manutencao);
    }

    public void alterarStatus(Long id, String status) {
        Manutencao manutencao = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Manutenção não encontrada com o ID: " + id));
        manutencao.setStatus(status);
        repository.save(manutencao);
    }

    private void validarRequisitosAoSalvarManutencao(SalvarManutencaoDTO data) {
        if (Objects.nonNull(data.getId())) {
            boolean existe = repository.existsById(data.getId());
            if (!existe) {
                throw new IllegalArgumentException("Manutenção não encontrada com o ID: " + data.getId());
            }
        }
    }
}
