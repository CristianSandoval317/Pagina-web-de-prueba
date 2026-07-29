package mx.aragon.unam.larse.repository.usuario;

import mx.aragon.unam.larse.model.usuario.TipoUsuario;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {

    Optional<UsuarioEntity> findByEmail(String email);

    List<UsuarioEntity> findByTipoAndActivoTrue(TipoUsuario tipo);

    // Fase 2
    List<UsuarioEntity> findByActivoTrue();
    List<UsuarioEntity> findByAprobadoFalseAndActivoTrue();

    // AuthController
    boolean existsByEmail(String email);
    boolean existsByLinkedin(String linkedin);
}