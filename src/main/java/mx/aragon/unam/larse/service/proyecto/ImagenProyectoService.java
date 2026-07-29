package mx.aragon.unam.larse.service.proyecto;

import mx.aragon.unam.larse.model.proyecto.ImagenProyectoEntity;

import java.util.List;

public interface ImagenProyectoService {
    ImagenProyectoEntity save(ImagenProyectoEntity imagen);
    List<ImagenProyectoEntity> findAll();
    ImagenProyectoEntity findById(Long id);
    void deleteById(Integer id);
    List<ImagenProyectoEntity> findByProyectoId(Long proyectoId);
}
