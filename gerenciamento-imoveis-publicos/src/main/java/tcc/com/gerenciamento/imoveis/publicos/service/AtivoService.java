package tcc.com.gerenciamento.imoveis.publicos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tcc.com.gerenciamento.imoveis.publicos.dto.HistoricoMovimentacaoAtivoRequest;
import tcc.com.gerenciamento.imoveis.publicos.dto.ativo.SalvarAtivoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.ativo.AtivoDTO;
import tcc.com.gerenciamento.imoveis.publicos.dto.ativo.AtivoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Ativo;
import tcc.com.gerenciamento.imoveis.publicos.model.HistoricoMovimentacaoAtivo;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.repository.AtivoRepository;
import tcc.com.gerenciamento.imoveis.publicos.repository.HistoricoMovimentacaoAtivoRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AtivoService {

    private final AtivoRepository repository;
    private final HistoricoMovimentacaoAtivoRepository historicoMovimentacaoAtivoRepository;
    private final ImovelService imovelService;
    private HistoricoMovimentacaoAtivoService historicoMovimentacaoAtivoService;

    public void setHistoricoMovimentcaoService(HistoricoMovimentacaoAtivoService service) {
        this.historicoMovimentacaoAtivoService = service;
    }

    public AtivoDTO getAtivoDTO(Long id) {
        return repository.findById(id)
                .map(AtivoDTO::new)
                .orElseThrow(() ->
                        new IllegalArgumentException("Ativo não encontrado com o ID: " + id));
    }

    public Page<AtivoDTO> getListaDeAtivos(AtivoFiltroDTO filtro, Pageable pageable) {
        return repository.findByFiltros(filtro,
                pageable
        ).map(AtivoDTO::new);
    }

    public SalvarAtivoDTO salvarAtivo(SalvarAtivoDTO dto) throws Exception {

        validarRequisitosAoSalvarAtivo(dto);
        Imovel imovelParaSalvar = imovelService.getImovelModel(dto.getIdImovel());
        Boolean gerarMovimentacao = dto.getId() == null || isImovelDiferenteDoAtual(dto.getId(), dto.getIdImovel());
        Ativo ativo = dto.toModel();
        ativo.setImovel(imovelParaSalvar);
        ativo = repository.save(ativo);

        if(gerarMovimentacao) {
            LocalDate localDate = dto.getId() == null ? dto.getDataAquisicao() : LocalDate.now();
            criarMovimentacaoParaAtivo(ativo, localDate, "Movimentação criada automática ao salvar ativo");
        }


        return new SalvarAtivoDTO(ativo);
    }

    public boolean isImovelDiferenteDoAtual(Long idAtivo, Long idImovel) throws Exception {
        Ativo ativo = buscarPorIdEntidade(idAtivo);
        return !ativo.getImovel().getId().equals(idImovel);
    }

    public void criarMovimentacaoParaAtivo(Ativo ativo, LocalDate localDate, String descricao) {
        HistoricoMovimentacaoAtivoRequest request = new HistoricoMovimentacaoAtivoRequest();
        request.setIdAtivo(ativo.getId());
        request.setIdImovel(ativo.getImovel().getId());
        request.setDataMovimentacao(localDate);
        request.setDescricao(descricao);

        try {
            historicoMovimentacaoAtivoService.salvar(request);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar movimentação para o ativo: " + ativo.getId(), e);
        }
    }

    public Ativo buscarPorIdEntidade(Long id) throws Exception {
        return repository.findById(id)
                .orElseThrow(() -> new Exception("Ativo não encontrado com o ID: " + id));
    }

    public void delete(Long id) {
        Ativo ativo = repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Ativo não encontrado com o ID: " + id));
        repository.delete(ativo);
    }

    private void validarRequisitosAoSalvarAtivo(SalvarAtivoDTO data) {
        if (Objects.nonNull(data.getId())) {
            boolean existe = repository.existsById(data.getId());
            if (!existe) {
                throw new IllegalArgumentException("Ativo não encontrado com o ID: " + data.getId());
            }
        }
    }

    public void atualizarImovelDoAtivoPeloHistorico(Long idAtivo) throws Exception {
        List<HistoricoMovimentacaoAtivo> historicos = historicoMovimentacaoAtivoRepository
                .findByIdAtivoOrderByDataMovimentacaoDesc(idAtivo);

        if (historicos.isEmpty()) {
            throw new Exception("Nenhum histórico de movimentação encontrado para o ativo com ID: " + idAtivo);
        }

        HistoricoMovimentacaoAtivo historicoRecente = historicos.get(0);
        Ativo ativo = buscarPorIdEntidade(idAtivo);
        ativo.setImovel(historicoRecente.getImovel());

        repository.save(ativo);
    }
}
