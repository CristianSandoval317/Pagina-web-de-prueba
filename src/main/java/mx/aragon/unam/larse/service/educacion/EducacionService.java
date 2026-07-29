package mx.aragon.unam.larse.service.educacion;


import mx.aragon.unam.larse.model.educacion.EducacionEntity;

import java.util.List;

public interface EducacionService {
    EducacionEntity save(EducacionEntity educacion);
    List<EducacionEntity> findAll();
    EducacionEntity findById(Integer id);
    void deleteById(Integer id);
    List<EducacionEntity> findByUsuarioId(Integer usuarioId);
}
