package mx.aragon.unam.larse.service.proyecto;

import mx.aragon.unam.larse.model.proyecto.EstadoProyecto;
import mx.aragon.unam.larse.model.proyecto.ProyectoEntity;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.repository.proyecto.ProyectoRepository;
import mx.aragon.unam.larse.repository.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProyectoServiceImpl implements ProyectoService {

    @Autowired
    private ProyectoRepository proyectoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public ProyectoEntity save(ProyectoEntity proyecto) {
        proyecto.setFechaActualizacion(LocalDateTime.now());
        return proyectoRepository.save(proyecto);
    }

    @Override
    public List<ProyectoEntity> findAll() {
        return proyectoRepository.findAll();
    }

    @Override
    public ProyectoEntity findById(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado: " + id));
    }

    @Override
    public void deleteById(Long id) {
        proyectoRepository.deleteById(id);
    }

    @Override
    public List<ProyectoEntity> findByAutor(Integer autorId) {
        return proyectoRepository.findByAutor_Id(autorId);
    }

    @Override
    public List<ProyectoEntity> findByEstado(EstadoProyecto estado) {
        return proyectoRepository.findByEstado(estado);
    }

    @Override
    public List<ProyectoEntity> findPendientes() {
        return proyectoRepository.findByEstadoAprobacion("PENDIENTE");
    }

    @Override
    public void aprobar(Long id) {
        ProyectoEntity p = proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado: " + id));
        p.setEstadoAprobacion("APROBADO");
        p.setFechaActualizacion(LocalDateTime.now());
        proyectoRepository.save(p);
    }

    @Override
    public void rechazar(Long id) {
        ProyectoEntity p = proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado: " + id));
        p.setEstadoAprobacion("RECHAZADO");
        p.setFechaActualizacion(LocalDateTime.now());
        proyectoRepository.save(p);
    }

    @Override
    public void enviarARevision(Long id) {
        ProyectoEntity p = proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado: " + id));
        p.setEstadoAprobacion("PENDIENTE");
        p.setFechaActualizacion(LocalDateTime.now());
        proyectoRepository.save(p);
    }

    @Override
    public List<ProyectoEntity> findByColaborador(UsuarioEntity usuario) {
        return proyectoRepository.findByColaboradoresContaining(usuario);
    }

    @Override
    public void agregarColaborador(Long proyectoId, Integer usuarioId) {
        ProyectoEntity proyecto = proyectoRepository.findById(proyectoId)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado: " + proyectoId));
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + usuarioId));
        if (!proyecto.getColaboradores().contains(usuario)) {
            proyecto.getColaboradores().add(usuario);
            proyectoRepository.save(proyecto);
        }
    }

    @Override
    public void quitarColaborador(Long proyectoId, Integer usuarioId) {
        ProyectoEntity proyecto = proyectoRepository.findById(proyectoId)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado: " + proyectoId));
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + usuarioId));
        proyecto.getColaboradores().remove(usuario);
        proyectoRepository.save(proyecto);
    }
}