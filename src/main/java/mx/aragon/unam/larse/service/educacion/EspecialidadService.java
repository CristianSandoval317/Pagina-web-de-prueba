package mx.aragon.unam.larse.service.educacion;

import mx.aragon.unam.larse.model.educacion.EspecialidadEntity;

import java.util.List;

public interface EspecialidadService {
    EspecialidadEntity save(EspecialidadEntity especialidad);
    List<EspecialidadEntity> findAll();
    EspecialidadEntity findById(Integer id);
    void deleteById(Integer id);
    List<EspecialidadEntity> findByUsuarioId(Integer usuarioId);
}
