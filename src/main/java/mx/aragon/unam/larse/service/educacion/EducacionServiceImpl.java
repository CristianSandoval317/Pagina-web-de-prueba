package mx.aragon.unam.larse.service.educacion;

import mx.aragon.unam.larse.model.educacion.EducacionEntity;
import mx.aragon.unam.larse.repository.educacion.EducacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EducacionServiceImpl implements EducacionService {

    private final EducacionRepository educacionRepository;

    @Autowired
    public EducacionServiceImpl(EducacionRepository educacionRepository) {
        this.educacionRepository = educacionRepository;
    }

    @Override
    public EducacionEntity save(EducacionEntity educacion) {
        return educacionRepository.save(educacion);
    }

    @Override
    public List<EducacionEntity> findAll() {
        return educacionRepository.findAll();
    }

    @Override
    public EducacionEntity findById(Integer id) {
        return educacionRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Integer id) {
        educacionRepository.deleteById(id);
    }

    @Override
    public List<EducacionEntity> findByUsuarioId(Integer usuarioId) {
        return educacionRepository.findByUsuarioId(usuarioId);
    }
}
