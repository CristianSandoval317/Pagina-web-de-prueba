package mx.aragon.unam.larse.service.perfil;

import mx.aragon.unam.larse.model.perfil.CambioPerfilPendienteEntity;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;

import java.util.List;

public interface PerfilService {

    void guardarBorrador(Integer usuarioId, UsuarioEntity datos);
    void enviarARevision(Integer usuarioId, UsuarioEntity datos);
    List<CambioPerfilPendienteEntity> findPendientes();
    void aprobarCambio(Integer cambioId);
    void rechazarCambio(Integer cambioId);
    boolean tieneCambioPendiente(Integer usuarioId);
}