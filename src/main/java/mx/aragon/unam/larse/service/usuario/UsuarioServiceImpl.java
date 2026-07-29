package mx.aragon.unam.larse.service.usuario;

import mx.aragon.unam.larse.model.usuario.TipoUsuario;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.repository.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UsuarioEntity save(UsuarioEntity usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public List<UsuarioEntity> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<UsuarioEntity> findById(Integer id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public List<UsuarioEntity> findByTipoAndActivo(String tipo, Boolean activo) {
        return usuarioRepository.findByTipoAndActivoTrue(TipoUsuario.valueOf(tipo));
    }

    @Override
    public List<UsuarioEntity> findByTipo(String tipo) {
        return usuarioRepository.findByTipoAndActivoTrue(TipoUsuario.valueOf(tipo));
    }

    // --- Fase 2 ---

    @Override
    public List<UsuarioEntity> findPendientes() {
        return usuarioRepository.findByAprobadoFalseAndActivoTrue();
    }

    @Override
    public List<UsuarioEntity> findActivos() {
        return usuarioRepository.findByActivoTrue();
    }

    @Override
    public UsuarioEntity findByEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + email));
    }

    @Override
    public void aprobar(Integer id) {
        UsuarioEntity u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + id));
        u.setAprobado(true);
        usuarioRepository.save(u);
    }

    @Override
    public void rechazar(Integer id) {
        UsuarioEntity u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + id));
        u.setActivo(false);
        usuarioRepository.save(u);
    }
}