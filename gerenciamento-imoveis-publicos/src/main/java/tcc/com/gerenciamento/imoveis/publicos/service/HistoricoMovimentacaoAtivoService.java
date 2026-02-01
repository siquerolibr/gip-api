package tcc.com.gerenciamento.imoveis.publicos.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tcc.com.gerenciamento.imoveis.publicos.dto.HistoricoMovimentacaoAtivoRequest;
import tcc.com.gerenciamento.imoveis.publicos.dto.HistoricoMovimentacaoAtivoDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Ativo;
import tcc.com.gerenciamento.imoveis.publicos.model.HistoricoMovimentacaoAtivo;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;
import tcc.com.gerenciamento.imoveis.publicos.repository.HistoricoMovimentacaoAtivoRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HistoricoMovimentacaoAtivoService {

    private final HistoricoMovimentacaoAtivoRepository historicoRepository;
    private final AtivoService ativoService;
    private final ImovelService imovelService;

    @PostConstruct
    public void init() {
        ativoService.setHistoricoMovimentcaoService(this);
    }

    public List<HistoricoMovimentacaoAtivoDTO> listarTodos() {
        return historicoRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    
    public List<HistoricoMovimentacaoAtivoDTO> buscarPorAtivo(Long idAtivo) {
        return historicoRepository.findByIdAtivoOrderByDataMovimentacaoDesc(idAtivo).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public HistoricoMovimentacaoAtivoDTO buscarPorId(Long id) throws Exception {
        return historicoRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new Exception("Histórico de movimentação não encontrado com o ID: " + id));
    }

    public HistoricoMovimentacaoAtivoDTO salvar(HistoricoMovimentacaoAtivoRequest request) throws Exception {
        HistoricoMovimentacaoAtivo historico = toEntity(request);
        historicoRepository.save(historico);
        ativoService.atualizarImovelDoAtivoPeloHistorico(historico.getAtivo().getId());
        return toResponse(historico);
    }

    public HistoricoMovimentacaoAtivoDTO atualizar(Long id, HistoricoMovimentacaoAtivoRequest request) throws Exception {
        return historicoRepository.findById(id)
                .map(historico -> {
                    try {
                        atualizarDados(historico, request);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    return toResponse(historicoRepository.save(historico));
                })
                .orElseThrow(() -> new Exception("Histórico de movimentação não encontrado com o ID: " + id));
    }

    public void deletar(Long id) throws Exception {
        HistoricoMovimentacaoAtivo historicoMovimentacaoAtivo = historicoRepository.findById(id).get();
        Ativo ativo = historicoMovimentacaoAtivo.getAtivo();
        if (!historicoRepository.existsById(id)) {
            throw new Exception("Histórico de movimentação não encontrado com o ID: " + id);
        }
        historicoRepository.deleteById(id);
        ativoService.atualizarImovelDoAtivoPeloHistorico(ativo.getId());

    }

    private void atualizarDados(HistoricoMovimentacaoAtivo historico, HistoricoMovimentacaoAtivoRequest request) throws Exception {
        Ativo ativo = ativoService.buscarPorIdEntidade(request.getIdAtivo());
        Imovel imovel = imovelService.getImovelModel(request.getIdImovel());
        
        historico.setAtivo(ativo);
        historico.setImovel(imovel);
        historico.setDataMovimentacao(request.getDataMovimentacao());
        historico.setDescricao(request.getDescricao());
    }

    private HistoricoMovimentacaoAtivo toEntity(HistoricoMovimentacaoAtivoRequest request) throws Exception {
        Ativo ativo = ativoService.buscarPorIdEntidade(request.getIdAtivo());
        Imovel imovel = imovelService.getImovelModel(request.getIdImovel());
        
        HistoricoMovimentacaoAtivo historico = new HistoricoMovimentacaoAtivo();
        historico.setAtivo(ativo);
        historico.setImovel(imovel);
        historico.setDataMovimentacao(request.getDataMovimentacao());
        historico.setDescricao(request.getDescricao());
        
        return historico;
    }

    private HistoricoMovimentacaoAtivoDTO toResponse(HistoricoMovimentacaoAtivo historico) {
        HistoricoMovimentacaoAtivoDTO response = new HistoricoMovimentacaoAtivoDTO();
        response.setId(historico.getId());
        response.setIdAtivo(historico.getAtivo().getId());
        response.setIdImovel(historico.getImovel().getId());
        response.setDataMovimentacao(historico.getDataMovimentacao());
        response.setDescricao(historico.getDescricao());
        response.setCriadoPor(historico.getCriadoPor());
        response.setDataHoraCriado(historico.getDataHoraCriado());
        response.setAtualizadoPor(historico.getAtualizadoPor());
        response.setDataHoraAtualizado(historico.getDataHoraAtualizado());
        return response;
    }
}
