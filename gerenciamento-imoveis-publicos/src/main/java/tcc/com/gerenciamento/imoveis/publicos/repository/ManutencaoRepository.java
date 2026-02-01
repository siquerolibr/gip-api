package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.dto.manutencao.ManutencaoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Manutencao;
import java.util.List;

@Repository
public interface ManutencaoRepository extends JpaRepository<Manutencao, Long> {

    @Query("SELECT m FROM Manutencao m " +
            "WHERE (:#{#filtro.filtroTipoManutencao} IS NULL OR LOWER(m.tipoManutencoes) LIKE LOWER(CONCAT('%', :#{#filtro.filtroTipoManutencao}, '%'))) "
            +
            "AND (:#{#filtro.filtroStatus} IS NULL OR LOWER(m.status) LIKE LOWER(CONCAT('%', :#{#filtro.filtroStatus}, '%'))) "
            +
            "AND (:#{#filtro.filtroResponsavel} IS NULL OR LOWER(m.responsavel) LIKE LOWER(CONCAT('%', :#{#filtro.filtroResponsavel}, '%'))) "
            +
            "AND (:#{#filtro.filtroCodigoImovel} IS NULL OR LOWER(m.imovel.codigoImovel) LIKE LOWER(CONCAT('%', :#{#filtro.filtroCodigoImovel}, '%'))) "
            +
            "AND (:#{#filtro.filtroIdAprovador} IS NULL OR m.idUsuarioAprovador = :#{#filtro.filtroIdAprovador}) ")

    Page<Manutencao> searchManutencoes(@Param("filtro") ManutencaoFiltroDTO filtro, Pageable pageable);

    List<Manutencao> findByImovelId(Long idImovel);

    List<Manutencao> findByImovelSetorPublicoId(Long idSetorPublico);
}
