package mx.aragon.unam.larse.service.evento;

import lombok.RequiredArgsConstructor;
import mx.aragon.unam.larse.model.evento.EventoEntity;
import mx.aragon.unam.larse.model.evento.TipoEvento;
import mx.aragon.unam.larse.repository.evento.EventoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventoServiceImpl implements EventoService {

    private final EventoRepository eventoRepository;

    @Override
    public EventoEntity save(EventoEntity evento) {
        return eventoRepository.save(evento);
    }

    @Override
    public List<EventoEntity> findAll() {
        return eventoRepository.findAll();
    }

    @Override
    public Optional<EventoEntity> findById(Long id) {
        return eventoRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        eventoRepository.deleteById(id);
    }

    @Override
    public List<EventoEntity> findByTipo(String tipo) {
        return eventoRepository.findByEvento(TipoEvento.valueOf(tipo));
    }
}
