package mx.aragon.unam.larse.service.evento;

import mx.aragon.unam.larse.model.evento.EventoImagenEntity;

import java.util.List;
import java.util.Optional;

public interface EventoImagenService {

    EventoImagenEntity save(EventoImagenEntity imagen);
    List<EventoImagenEntity> findAll();
    Optional<EventoImagenEntity> findById(Long id);
    void deleteById(Long id);
    List<EventoImagenEntity> findByEventoId(Long eventoId);
}
