package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.model.Documento;

import java.util.List;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {

    @Query("select D from Documento D " +
            "where ( " +
            "lower(D.nomeArquivo) like lower(concat('%', :search, '%')) " +
            "OR lower(D.nomeTabela) like lower(concat('%', :search, '%')) " +
            "OR cast(D.idTabela as string) like concat('%', :search, '%') " +
            ")")
    Page<Documento> buscarDocumentos(String search, Pageable pageable);

    List<Documento> findByIdTabelaAndNomeTabela(Long idTabela, String nomeTabela);
}
