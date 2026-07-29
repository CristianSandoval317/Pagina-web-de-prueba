package mx.aragon.unam.larse.service.proyecto;

import mx.aragon.unam.larse.model.proyecto.EstadoProyecto;
import mx.aragon.unam.larse.model.proyecto.ProyectoEntity;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;

import java.util.List;

public interface ProyectoService {

    ProyectoEntity save(ProyectoEntity proyecto);
    List<ProyectoEntity> findAll();
    ProyectoEntity findById(Long id);
    void deleteById(Long id);

    // Por autor (INVESTIGADOR)
    List<ProyectoEntity> findByAutor(Integer autorId);

    // Por estado
    List<ProyectoEntity> findByEstado(EstadoProyecto estado);

    // Fase 2: aprobación
    List<ProyectoEntity> findPendientes();
    void aprobar(Long id);
    void rechazar(Long id);
    void enviarARevision(Long id);

    // Fase 4: colaboradores (ESTUDIANTE)
    List<ProyectoEntity> findByColaborador(UsuarioEntity usuario);
    void agregarColaborador(Long proyectoId, Integer usuarioId);
    void quitarColaborador(Long proyectoId, Integer usuarioId);
}