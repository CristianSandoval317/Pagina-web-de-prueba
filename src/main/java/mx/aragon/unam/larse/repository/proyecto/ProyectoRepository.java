package mx.aragon.unam.larse.repository.proyecto;

import mx.aragon.unam.larse.model.proyecto.EstadoProyecto;
import mx.aragon.unam.larse.model.proyecto.ProyectoEntity;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProyectoRepository extends JpaRepository<ProyectoEntity, Long> {

    // Por autor (INVESTIGADOR)
    List<ProyectoEntity> findByAutor_Id(Integer autorId);

    // Por estado de aprobación
    List<ProyectoEntity> findByEstadoAprobacion(String estadoAprobacion);

    // Por estado del proyecto
    List<ProyectoEntity> findByEstado(EstadoProyecto estado);

    // Proyectos donde el usuario es colaborador (ESTUDIANTE)
    List<ProyectoEntity> findByColaboradoresContaining(UsuarioEntity usuario);
}