package mx.aragon.unam.larse.service.evento;

import lombok.RequiredArgsConstructor;
import mx.aragon.unam.larse.model.evento.EventoImagenEntity;
import mx.aragon.unam.larse.repository.evento.EventoImagenRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventoImagenServiceImpl implements EventoImagenService {

    private final EventoImagenRepository imagenRepository;

    @Override
    public EventoImagenEntity save(EventoImagenEntity imagen) {
        return imagenRepository.save(imagen);
    }

    @Override
    public List<EventoImagenEntity> findAll() {
        return imagenRepository.findAll();
    }

    @Override
    public Optional<EventoImagenEntity> findById(Long id) {
        return imagenRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        imagenRepository.deleteById(id);
    }

    @Override
    public List<EventoImagenEntity> findByEventoId(Long eventoId) {
        return imagenRepository.findByEventoId(eventoId);
    }
}
