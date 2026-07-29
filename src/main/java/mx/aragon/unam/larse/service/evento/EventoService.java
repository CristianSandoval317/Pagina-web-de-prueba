package mx.aragon.unam.larse.service.evento;

import mx.aragon.unam.larse.model.evento.EventoEntity;

import java.util.List;
import java.util.Optional;

public interface EventoService {
    EventoEntity save(EventoEntity evento);
    List<EventoEntity> findAll();
    Optional<EventoEntity> findById(Long id);
    void deleteById(Long id);
    List<EventoEntity> findByTipo(String tipo);
}
