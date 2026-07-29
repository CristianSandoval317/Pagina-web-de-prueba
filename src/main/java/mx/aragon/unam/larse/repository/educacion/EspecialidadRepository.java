package mx.aragon.unam.larse.repository.educacion;

import mx.aragon.unam.larse.model.educacion.EspecialidadEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EspecialidadRepository extends JpaRepository<EspecialidadEntity, Integer> {
    List<EspecialidadEntity> findByUsuarioId(Integer usuarioId);
}
