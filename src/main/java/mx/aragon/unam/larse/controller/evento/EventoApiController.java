package mx.aragon.unam.larse.controller.evento;

import lombok.RequiredArgsConstructor;
import mx.aragon.unam.larse.model.evento.EventoEntity;
import mx.aragon.unam.larse.model.evento.EventoImagenEntity;
import mx.aragon.unam.larse.service.evento.EventoImagenService;
import mx.aragon.unam.larse.service.evento.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/eventos")
public class EventoApiController {

    private final EventoService eventoService;
    private final EventoImagenService imagenService;

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> obtenerEvento(@PathVariable Long id) {
        try {
            // Obtener el evento
            EventoEntity evento = eventoService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

            // Obtener las imágenes de la galería
            List<EventoImagenEntity> galeria = imagenService.findByEventoId(id);

            // Construir el DTO manualmente
            Map<String, Object> response = new HashMap<>();
            response.put("id", evento.getId());
            response.put("titulo", evento.getTitulo());
            response.put("descripcionCorta", evento.getDescripcionCorta());
            response.put("descripcionCompleta", evento.getDescripcionLarga());
            response.put("imagenPrincipal", evento.getImagenPrincipal());
            response.put("tipoEvento", evento.getEvento() != null ? evento.getEvento().name() : "");

            // Formatear fecha
            if (evento.getFechaEventos() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d 'de' MMMM, yyyy", new Locale("es", "ES"));
                response.put("fecha", evento.getFechaEventos().format(formatter));
            } else {
                response.put("fecha", "Fecha no especificada");
            }

            // Construir lista de imágenes para el carrusel
            List<String> imagenes = new ArrayList<>();

            // Si hay galería, usar esas imágenes
            if (galeria != null && !galeria.isEmpty()) {
                imagenes = galeria.stream()
                        .map(EventoImagenEntity::getUrlImagen)
                        .collect(Collectors.toList());
            } else if (evento.getImagenPrincipal() != null) {
                // Si no hay galería, usar la imagen principal
                imagenes.add(evento.getImagenPrincipal());
            }

            response.put("imagenes", imagenes);

            System.out.println("API Response para evento " + id + ":");
            System.out.println("   Título: " + evento.getTitulo());
            System.out.println("   Imágenes en galería: " + imagenes.size());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            System.err.println("Error al obtener evento " + id + ": " + e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}