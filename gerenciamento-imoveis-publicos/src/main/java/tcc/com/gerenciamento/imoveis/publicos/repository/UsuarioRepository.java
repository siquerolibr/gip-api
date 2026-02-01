package tcc.com.gerenciamento.imoveis.publicos.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tcc.com.gerenciamento.imoveis.publicos.model.Usuario;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmailEqualsIgnoreCase(String email);

    Optional<Usuario> findByEmailIgnoreCase(String email);

    @Query("""
        SELECT u FROM Usuario u
        WHERE (:search IS NULL OR LOWER(u.nome) LIKE LOWER(CONCAT('%', :search, '%')) 
               OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')))
    """)
    List<Usuario> buscarTodosUsuarios(@Param("search") String search);
                                       
    @Query("""
        SELECT u FROM Usuario u
        WHERE (:perfil IS NULL OR LOWER(u.perfil) = LOWER(:perfil))
    """)
    List<Usuario> buscarUsuariosPorPerfil(
        @Param("perfil") String perfil
    );

    @Query("""
        SELECT u FROM Usuario u
        WHERE (:search IS NULL OR LOWER(u.nome) LIKE LOWER(CONCAT('%', :search, '%')) 
               OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')))
    """)
    Page<Usuario> buscarUsuariosPaginado(@Param("search") String search,
                                         Pageable pageable);
    
    boolean existsByPerfilIgnoreCase(String perfil);
}
