package mx.aragon.unam.larse.repository.perfil;

import mx.aragon.unam.larse.model.perfil.CambioPerfilPendienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CambioPerfilPendienteRepository extends JpaRepository<CambioPerfilPendienteEntity, Integer> {

    List<CambioPerfilPendienteEntity> findByEstado(String estado);
    Optional<CambioPerfilPendienteEntity> findByUsuario_IdAndEstado(Integer usuarioId, String estado);
    boolean existsByUsuario_IdAndEstado(Integer usuarioId, String estado);
}