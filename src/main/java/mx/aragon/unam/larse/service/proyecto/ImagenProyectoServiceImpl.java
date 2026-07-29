package mx.aragon.unam.larse.service.proyecto;
import mx.aragon.unam.larse.model.proyecto.ImagenProyectoEntity;
import mx.aragon.unam.larse.repository.proyecto.ImagenProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImagenProyectoServiceImpl implements ImagenProyectoService {

    private final ImagenProyectoRepository imagenProyectoRepository;

    @Autowired
    public ImagenProyectoServiceImpl(ImagenProyectoRepository imagenProyectoRepository) {
        this.imagenProyectoRepository = imagenProyectoRepository;
    }

    @Override
    public ImagenProyectoEntity save(ImagenProyectoEntity imagen) {
        return imagenProyectoRepository.save(imagen);
    }

    @Override
    public List<ImagenProyectoEntity> findAll() {
        return imagenProyectoRepository.findAll();
    }

    @Override
    public ImagenProyectoEntity findById(Long id) {
        return imagenProyectoRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Integer id) {
        imagenProyectoRepository.deleteById(Long.valueOf(id));
    }

    @Override
    public List<ImagenProyectoEntity> findByProyectoId(Long proyectoId) {
        return imagenProyectoRepository.findByProyectoId(proyectoId);
    }
}
