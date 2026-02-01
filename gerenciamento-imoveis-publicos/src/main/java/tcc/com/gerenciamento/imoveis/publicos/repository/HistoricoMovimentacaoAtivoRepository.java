package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.model.HistoricoMovimentacaoAtivo;

import java.util.List;

@Repository
public interface HistoricoMovimentacaoAtivoRepository extends JpaRepository<HistoricoMovimentacaoAtivo, Long> {
    
    @Query("SELECT h FROM HistoricoMovimentacaoAtivo h " +
           "JOIN FETCH h.ativo a " +
           "JOIN FETCH h.imovel i " +
           "WHERE a.id = :idAtivo " +
           "ORDER BY h.dataMovimentacao DESC")
    List<HistoricoMovimentacaoAtivo> findByIdAtivoOrderByDataMovimentacaoDesc(@Param("idAtivo") Long idAtivo);
}
