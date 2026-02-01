package tcc.com.gerenciamento.imoveis.publicos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tcc.com.gerenciamento.imoveis.publicos.dto.imovel.ImovelFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.imovel.SalvarImovelDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.imovel.ImovelDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.model.SetorPublico;
import tcc.com.gerenciamento.imoveis.publicos.repository.ImovelRepository;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ImovelService {

    private final ImovelRepository repository;
    private final SetorPublicoService setorPublicoService;

    public Imovel getImovelModel(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Imóvel não encontrado com o ID: " + id));
    }


    public ImovelDTO getImovel(Long id) {
        return repository.findById(id)
                .map(ImovelDTO::new)
                .orElseThrow(() ->
                        new IllegalArgumentException("Imóvel não encontrado com o ID: " + id));
    }

    public Page<ImovelDTO> getListaDeImoveis(ImovelFiltroDTO imovelFiltroDTO, Pageable pageable) {
        return repository.buscarImoveisPaginado(imovelFiltroDTO, pageable)
                .map(ImovelDTO::new);
    }

    public SalvarImovelDTO salvarImovel(SalvarImovelDTO data) {

        validarRequisitosAoSalvarImovel(data);

        SetorPublico setorPublico = setorPublicoService.getSetorPublicoModel(data.getIdSetorPublico());
        Imovel imovel = data.toModel();
        imovel.setSetorPublico(setorPublico);

        imovel = repository.save(imovel);

        return new SalvarImovelDTO(imovel);
    }

    public void delete(Long id) {
        Imovel imovel = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Imóvel não encontrado com o ID: " + id));
        repository.delete(imovel);
    }

    private void validarRequisitosAoSalvarImovel(SalvarImovelDTO data) {
        if (Objects.nonNull(data.getId())) {
            boolean existe = repository.existsById(data.getId());
            if (!existe) {
                throw new IllegalArgumentException("Imóvel não encontrado com o ID: " + data.getId());
            }
        }
    }

    public List<ImovelDTO> getListaDeImoveisCompleta() {
        return repository.findAll().stream().map(ImovelDTO::new).toList();
    }
}
