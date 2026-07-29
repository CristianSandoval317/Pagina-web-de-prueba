package mx.aragon.unam.larse.controller.evento;

import lombok.RequiredArgsConstructor;
import mx.aragon.unam.larse.model.evento.EventoEntity;
import mx.aragon.unam.larse.model.evento.EventoImagenEntity;
import mx.aragon.unam.larse.service.evento.EventoImagenService;
import mx.aragon.unam.larse.service.evento.EventoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService eventoService;
    private final EventoImagenService imagenService;

    @GetMapping
    public String listaEventos(Model model) {
        List<EventoEntity> lista = eventoService.findAll();
        System.out.println("EVENTOS ENCONTRADOS: " + lista.size());
        lista.forEach(e -> System.out.println(e.getTitulo()));

        model.addAttribute("eventos", lista);
        return "vistas/eventos/lista";
    }

    @GetMapping("/{id}")
    public String detalleEvento(@PathVariable Long id, Model model) {

        EventoEntity evento = eventoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        List<EventoImagenEntity> galeria = imagenService.findByEventoId(id);

        model.addAttribute("evento", evento);
        model.addAttribute("galeria", galeria);
        System.out.println("➡️ EVENTO OBTENIDO:");
        System.out.println("ID: " + evento.getId());
        System.out.println("TITULO: " + evento.getTitulo());
        System.out.println("DESC LARGA: " + evento.getDescripcionLarga());
        System.out.println("IMAGEN PRINCIPAL: " + evento.getImagenPrincipal());


        return "vistas/eventos/detalle";
    }


}
