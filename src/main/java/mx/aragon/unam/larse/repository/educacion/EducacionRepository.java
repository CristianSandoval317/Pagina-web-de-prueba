package mx.aragon.unam.larse.repository.educacion;

import mx.aragon.unam.larse.model.educacion.EducacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducacionRepository extends JpaRepository<EducacionEntity, Integer> {
    List<EducacionEntity> findByUsuarioId(Integer usuarioId);
}
