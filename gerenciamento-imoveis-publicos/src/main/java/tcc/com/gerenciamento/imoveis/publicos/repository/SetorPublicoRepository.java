package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.model.SetorPublico;

@Repository
public interface SetorPublicoRepository extends JpaRepository<SetorPublico, Long> {
    @Query("select S from SetorPublico S " +
            "where ( " +
            "lower(S.nome) like lower('%' || :search || '%') " +
            ")")
    Page<SetorPublico> buscarSetoresPublicosPaginado(String search, Pageable pageable);
}
