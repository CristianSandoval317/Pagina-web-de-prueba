package mx.aragon.unam.larse.service.perfil;

import mx.aragon.unam.larse.model.perfil.CambioPerfilPendienteEntity;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.repository.perfil.CambioPerfilPendienteRepository;
import mx.aragon.unam.larse.repository.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PerfilServiceImpl implements PerfilService {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private CambioPerfilPendienteRepository cambioRepository;

    @Override
    @Transactional
    public void guardarBorrador(Integer usuarioId, UsuarioEntity datos) {
        UsuarioEntity u = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        u.setNombres(datos.getNombres());
        u.setApPaterno(datos.getApPaterno());
        u.setApMaterno(datos.getApMaterno());
        u.setTelefono(datos.getTelefono());
        u.setBiografia(datos.getBiografia());
        u.setFormacion(datos.getFormacion());
        usuarioRepository.save(u);
    }

    @Override
    @Transactional
    public void enviarARevision(Integer usuarioId, UsuarioEntity datos) {
        UsuarioEntity u = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Si ya tiene uno pendiente, lo reemplaza
        cambioRepository.findByUsuario_IdAndEstado(usuarioId, "PENDIENTE")
                .ifPresent(cambioRepository::delete);

        CambioPerfilPendienteEntity cambio = CambioPerfilPendienteEntity.builder()
                .usuario(u)
                .nombres(datos.getNombres())
                .apPaterno(datos.getApPaterno())
                .apMaterno(datos.getApMaterno())
                .telefono(datos.getTelefono())
                .biografia(datos.getBiografia())
                .formacion(datos.getFormacion())
                .fechaSolicitud(LocalDateTime.now())
                .estado("PENDIENTE")
                .build();

        cambioRepository.save(cambio);
    }

    @Override
    public List<CambioPerfilPendienteEntity> findPendientes() {
        return cambioRepository.findByEstado("PENDIENTE");
    }

    @Override
    @Transactional
    public void aprobarCambio(Integer cambioId) {
        CambioPerfilPendienteEntity cambio = cambioRepository.findById(cambioId)
                .orElseThrow(() -> new RuntimeException("Cambio no encontrado"));

        UsuarioEntity u = cambio.getUsuario();
        u.setNombres(cambio.getNombres());
        u.setApPaterno(cambio.getApPaterno());
        u.setApMaterno(cambio.getApMaterno());
        u.setTelefono(cambio.getTelefono());
        u.setBiografia(cambio.getBiografia());
        u.setFormacion(cambio.getFormacion());
        usuarioRepository.save(u);

        cambio.setEstado("APROBADO");
        cambioRepository.save(cambio);
    }

    @Override
    @Transactional
    public void rechazarCambio(Integer cambioId) {
        CambioPerfilPendienteEntity cambio = cambioRepository.findById(cambioId)
                .orElseThrow(() -> new RuntimeException("Cambio no encontrado"));
        cambio.setEstado("RECHAZADO");
        cambioRepository.save(cambio);
    }

    @Override
    public boolean tieneCambioPendiente(Integer usuarioId) {
        return cambioRepository.existsByUsuario_IdAndEstado(usuarioId, "PENDIENTE");
    }
}