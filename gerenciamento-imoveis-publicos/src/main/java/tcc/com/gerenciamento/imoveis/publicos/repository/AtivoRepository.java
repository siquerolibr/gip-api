package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.dto.ativo.AtivoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Ativo;
import java.util.List;

@Repository
public interface AtivoRepository extends JpaRepository<Ativo, Long> {

        @Query("select A from Ativo A " +
                        "where (" +
                        "lower(A.codigoPatrimonio) like lower(concat('%', :search, '%')) or " +
                        "lower(A.descricao) like lower(concat('%', :search, '%')) or " +
                        "lower(A.tipoAtivo) like lower(concat('%', :search, '%')) or " +
                        "lower(A.estadoConservacao) like lower(concat('%', :search, '%')) or " +
                        "lower(A.localizacaoAtual) like lower(concat('%', :search, '%'))" +
                        ")")
        Page<Ativo> searchAtivos(@Param("search") String search, Pageable pageable);

        @Query("SELECT a FROM Ativo a " +
                        "JOIN a.imovel i " +
                        "WHERE " +
                        "(:#{#filtro.idImovel} IS NULL OR i.id = :#{#filtro.idImovel}) AND " +
                        "(:#{#filtro.codigoPatrimonio} IS NULL OR LOWER(a.codigoPatrimonio) LIKE LOWER(CONCAT('%', :#{#filtro.codigoPatrimonio}, '%'))) AND "
                        +
                        "(:#{#filtro.descricao} IS NULL OR LOWER(a.descricao) LIKE LOWER(CONCAT('%', :#{#filtro.descricao}, '%'))) AND "
                        +
                        "(:#{#filtro.estadoConservacao} IS NULL OR LOWER(a.estadoConservacao) LIKE LOWER(CONCAT('%', :#{#filtro.estadoConservacao}, '%'))) AND "
                        +
                        "(:#{#filtro.localizacaoAtual} IS NULL OR LOWER(a.localizacaoAtual) LIKE LOWER(CONCAT('%', :#{#filtro.localizacaoAtual}, '%')))")
        Page<Ativo> findByFiltros(@Param("filtro") AtivoFiltroDTO filtro, Pageable pageable);

        List<Ativo> findByImovelId(Long idImovel);
}
