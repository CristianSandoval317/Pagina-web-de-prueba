package mx.aragon.unam.larse.repository.evento;

import mx.aragon.unam.larse.model.evento.EventoImagenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoImagenRepository extends JpaRepository<EventoImagenEntity, Long> {
    List<EventoImagenEntity> findByEventoId(Long eventoId);
}
