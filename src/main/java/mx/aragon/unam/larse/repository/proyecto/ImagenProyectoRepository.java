package mx.aragon.unam.larse.repository.proyecto;

import mx.aragon.unam.larse.model.proyecto.ImagenProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImagenProyectoRepository extends JpaRepository<ImagenProyectoEntity, Long> {
    List<ImagenProyectoEntity> findByProyectoId(Long proyectoId);
}
