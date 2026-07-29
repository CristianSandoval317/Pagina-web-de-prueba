package mx.aragon.unam.larse.service.educacion;

import mx.aragon.unam.larse.model.educacion.EspecialidadEntity;
import mx.aragon.unam.larse.repository.educacion.EspecialidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadServiceImpl implements EspecialidadService {

    private final EspecialidadRepository especialidadRepository;

    @Autowired
    public EspecialidadServiceImpl(EspecialidadRepository especialidadRepository) {
        this.especialidadRepository = especialidadRepository;
    }

    @Override
    public EspecialidadEntity save(EspecialidadEntity especialidad) {
        return especialidadRepository.save(especialidad);
    }

    @Override
    public List<EspecialidadEntity> findAll() {
        return especialidadRepository.findAll();
    }

    @Override
    public EspecialidadEntity findById(Integer id) {
        return especialidadRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Integer id) {
        especialidadRepository.deleteById(id);
    }

    @Override
    public List<EspecialidadEntity> findByUsuarioId(Integer usuarioId) {
        return especialidadRepository.findByUsuarioId(usuarioId);
    }
}
