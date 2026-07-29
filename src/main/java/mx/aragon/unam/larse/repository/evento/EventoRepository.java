package mx.aragon.unam.larse.repository.evento;

import mx.aragon.unam.larse.model.evento.EventoEntity;
import mx.aragon.unam.larse.model.evento.TipoEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<EventoEntity, Long> {
    List<EventoEntity> findByEvento(TipoEvento evento);
}
