package mx.aragon.unam.larse.service.usuario;

import mx.aragon.unam.larse.model.usuario.UsuarioEntity;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    UsuarioEntity save(UsuarioEntity usuario);
    List<UsuarioEntity> findAll();
    Optional<UsuarioEntity> findById(Integer id);
    void deleteById(Integer id);

    List<UsuarioEntity> findByTipoAndActivo(String tipo, Boolean activo);
    List<UsuarioEntity> findByTipo(String tipo);

    // Fase 2: dashboards
    List<UsuarioEntity> findPendientes();
    List<UsuarioEntity> findActivos();
    UsuarioEntity findByEmail(String email);
    void aprobar(Integer id);
    void rechazar(Integer id);
}