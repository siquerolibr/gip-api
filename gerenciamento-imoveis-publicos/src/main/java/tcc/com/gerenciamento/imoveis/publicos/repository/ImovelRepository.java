package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.dto.imovel.ImovelFiltroDTO;
import tcc.com.gerenciamento.imoveis.publicos.model.Imovel;

@Repository
public interface ImovelRepository extends JpaRepository<Imovel, Long> {

    @Query("SELECT i FROM Imovel i " +
            "WHERE (:#{#filtro.search} IS NULL OR " +
            "      LOWER(i.endereco) LIKE LOWER(CONCAT('%', :#{#filtro.search}, '%')) OR " +
            "      LOWER(i.codigoImovel) LIKE LOWER(CONCAT('%', :#{#filtro.search}, '%')) OR " +
            "      LOWER(i.bairro) LIKE LOWER(CONCAT('%', :#{#filtro.search}, '%')) OR " +
            "      LOWER(i.tipoUso) LIKE LOWER(CONCAT('%', :#{#filtro.search}, '%'))) " +
            "AND (:#{#filtro.filtroCodigoImovel} IS NULL OR LOWER(i.codigoImovel) LIKE LOWER(CONCAT('%',:#{#filtro.filtroCodigoImovel},'%'))) " +
            "AND (:#{#filtro.filtroEndereco} IS NULL OR LOWER(i.endereco) LIKE LOWER(CONCAT('%', :#{#filtro.filtroEndereco}, '%'))) " +
            "AND (:#{#filtro.filtroProprietario} IS NULL OR LOWER(i.nomeProprietario) LIKE LOWER(CONCAT('%', :#{#filtro.filtroProprietario}, '%'))) " +
            "AND (:#{#filtro.filtroSituacao} IS NULL OR LOWER(i.situacao) = LOWER(:#{#filtro.filtroSituacao})) " +
            "AND (:#{#filtro.filtroTipoUso} IS NULL OR LOWER(i.tipoUso) = LOWER(:#{#filtro.filtroTipoUso})) " +
            "AND (:#{#filtro.filtroSetorPublico} IS NULL OR i.setorPublico.id = :#{#filtro.filtroSetorPublico})")
    Page<Imovel> buscarImoveisPaginado(ImovelFiltroDTO filtro, Pageable pageable);

}
