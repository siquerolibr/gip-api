package tcc.com.gerenciamento.imoveis.publicos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import tcc.com.gerenciamento.imoveis.publicos.dto.setorpublico.SalvarSetorPublicoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.setorpublico.SetorPublicoDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.SetorPublico;
import tcc.com.gerenciamento.imoveis.publicos.repository.SetorPublicoRepository;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SetorPublicoService {

    private final SetorPublicoRepository repository;

    public SetorPublico getSetorPublicoModel(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Setor Público não encontrado com o ID: " + id));
    }

    public SetorPublicoDTO getSetorPublico(Long id) {
        return repository.findById(id)
                .map(SetorPublicoDTO::new)
                .orElseThrow(() -> new IllegalArgumentException("Setor Público não encontrado com o ID: " + id));
    }

    public List<SetorPublicoDTO> getListaDeSetorPublico() {
        return repository.findAll().stream()
                .map(SetorPublicoDTO::new)
                .toList();
    }

    public Page<SetorPublicoDTO> getListaPaginadaSetorPublico(String search, Pageable pageable) {
        return repository.buscarSetoresPublicosPaginado(search, pageable)
                .map(SetorPublicoDTO::new);
    }

    public SalvarSetorPublicoDTO salvarSetorPublico(SalvarSetorPublicoDTO data) {
        validarRequisitosAoSalvarSetorPublico(data);
        SetorPublico setorParaSalvar = data.toModel();
        repository.save(setorParaSalvar);
        return new SalvarSetorPublicoDTO(setorParaSalvar);
    }

    public void delete(Long id) {
        repository.findById(id).ifPresentOrElse(repository::delete,
                () -> {
                    throw new IllegalArgumentException("Setor Público não encontrado com o ID: " + id);
                }
        );
    }

    public void validarRequisitosAoSalvarSetorPublico(SalvarSetorPublicoDTO data) {
        if(Objects.nonNull(data.getId())) {
            repository.findById(data.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Setor Público não encontrado com o ID: " + data.getId()));
        }
    }

    public List<SetorPublicoDTO> getTodosSetoresPublicos() {
        return repository.findAll().stream().map(SetorPublicoDTO::new).toList();
    }
}
