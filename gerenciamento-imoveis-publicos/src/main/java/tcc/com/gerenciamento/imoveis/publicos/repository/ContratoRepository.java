package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.dto.contrato.ContratoFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Contrato;

import java.util.List;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {

    @Query("""
        SELECT c FROM Contrato c 
        WHERE (:#{#filtro.search} IS NULL OR 
               LOWER(c.tipoContrato) LIKE LOWER(CONCAT('%', :#{#filtro.search}, '%')) OR 
               LOWER(c.contratante) LIKE LOWER(CONCAT('%', :#{#filtro.search}, '%')) OR
               LOWER(c.status) LIKE LOWER(CONCAT('%', :#{#filtro.search}, '%')))
          AND (:#{#filtro.filtroTipoContrato} IS NULL OR c.tipoContrato = :#{#filtro.filtroTipoContrato})
          AND (:#{#filtro.dataDeCorte} IS NULL or (c.dataTermino) <= to_date(:#{#filtro.dataDeCorte}, 'YYYY-MM-DD'))
          AND (:#{#filtro.filtroIdImovel} IS NULL OR c.imovel.id = :#{#filtro.filtroIdImovel})
          AND (:#{#filtro.filtroContratante} IS NULL OR LOWER(c.contratante) LIKE LOWER(CONCAT('%', :#{#filtro.filtroContratante}, '%')))
          AND (:#{#filtro.filtroNomeProprietario} IS NULL OR LOWER(c.imovel.nomeProprietario) LIKE LOWER(CONCAT('%', :#{#filtro.filtroNomeProprietario}, '%')))
          AND (:#{#filtro.filtroDataInicio} IS NULL OR c.dataInicio = to_date(:#{#filtro.filtroDataInicio}, 'YYYY-MM-DD'))
          AND (:#{#filtro.filtroDataTermino} IS NULL OR c.dataTermino = to_date(:#{#filtro.filtroDataTermino}, 'YYYY-MM-DD'))
          AND (:#{#filtro.filtroStatus} IS NULL OR c.status = :#{#filtro.filtroStatus})
    """)
    Page<Contrato> filtrarContratos(@Param("filtro") ContratoFiltroDTO filtro, Pageable pageable);

    @Query("SELECT c FROM Contrato c WHERE c.dataTermino < CURRENT_DATE AND c.status = 'Ativo'")
    List<Contrato> buscarContratosVencidos();
}

