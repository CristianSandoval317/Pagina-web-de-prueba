package mx.aragon.unam.larse.controller.proyectos;
import mx.aragon.unam.larse.model.usuario.TipoUsuario;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import mx.aragon.unam.larse.model.proyecto.EstadoProyecto;
import mx.aragon.unam.larse.model.proyecto.ImagenProyectoEntity;
import mx.aragon.unam.larse.model.proyecto.ProyectoEntity;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.service.proyecto.ImagenProyectoService;
import mx.aragon.unam.larse.service.proyecto.ProyectoService;
import mx.aragon.unam.larse.service.usuario.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/proyectos")
public class ProyectoController {

    @Autowired
    private ProyectoService proyectoService;

    @Autowired
    private ImagenProyectoService imagenProyectoService;

    @Autowired
    private UsuarioService usuarioService;

    // ─── PÚBLICO ────────────────────────────────────────────

    @GetMapping
    public String listarProyectos(Model model) {
        model.addAttribute("proyectos", proyectoService.findAll());
        return "vistas/proyectos/proyectos";
    }

    @GetMapping("/detalle/{id}")
    public String detalleProyecto(@PathVariable Long id, Model model) throws Exception {
        ProyectoEntity proyecto = proyectoService.findById(id);
        List<ImagenProyectoEntity> imagenes = imagenProyectoService.findByProyectoId(id);

        ObjectMapper mapper = new ObjectMapper();
        List<String> tecnologias = proyecto.getTecnologias() != null ?
                mapper.readValue(proyecto.getTecnologias(), new TypeReference<>() {}) : List.of();
        List<String> equipo = proyecto.getEquipo() != null ?
                mapper.readValue(proyecto.getEquipo(), new TypeReference<>() {}) : List.of();
        List<String> logros = proyecto.getLogros() != null ?
                mapper.readValue(proyecto.getLogros(), new TypeReference<>() {}) : List.of();
        List<String> desafios = proyecto.getDesafios() != null ?
                mapper.readValue(proyecto.getDesafios(), new TypeReference<>() {}) : List.of();

        model.addAttribute("proyecto", proyecto);
        model.addAttribute("imagenes", imagenes);
        model.addAttribute("tecnologias", tecnologias);
        model.addAttribute("equipo", equipo);
        model.addAttribute("logros", logros);
        model.addAttribute("desafios", desafios);
        model.addAttribute("estados", EstadoProyecto.values());

        return "vistas/proyectos/proyecto_detalle";
    }

    // ─── MIS PROYECTOS (INVESTIGADOR + ESTUDIANTE) ──────────

    @GetMapping("/mis")
    public String misProyectos(Model model, Authentication auth) {
        UsuarioEntity usuario = usuarioService.findByEmail(auth.getName());

        if (usuario.getTipo() == TipoUsuario.ESTUDIANTE) {
            List<ProyectoEntity> proyectos = proyectoService.findByColaborador(usuario);
            model.addAttribute("proyectos", proyectos);
            model.addAttribute("rol", "ESTUDIANTE");
        } else {
            List<ProyectoEntity> proyectos = proyectoService.findByAutor(usuario.getId());
            model.addAttribute("proyectos", proyectos);
            model.addAttribute("rol", "INVESTIGADOR");
        }

        return "vistas/proyectos/mis";
    }

    // ─── CREAR (solo INVESTIGADOR) ───────────────────────────

    @GetMapping("/nuevo")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO')")
    public String nuevoForm(Model model) {
        model.addAttribute("proyecto", new ProyectoEntity());
        model.addAttribute("estados", EstadoProyecto.values());
        return "vistas/proyectos/nuevo";
    }

    @PostMapping("/nuevo")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO')")
    public String nuevoGuardar(@ModelAttribute ProyectoEntity proyecto,
                               Authentication auth) {
        UsuarioEntity autor = usuarioService.findByEmail(auth.getName());
        proyecto.setAutor(autor);
        proyecto.setEstadoAprobacion("BORRADOR");
        proyecto.setFechaPublicacion(LocalDate.now());
        proyecto.setFechaActualizacion(LocalDateTime.now());
        proyectoService.save(proyecto);
        return "redirect:/proyectos/mis";
    }

    // ─── EDITAR ──────────────────────────────────────────────

    @GetMapping("/editar/{id}")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO')")
    public String editarForm(@PathVariable Long id, Model model, Authentication auth) {
        ProyectoEntity proyecto = proyectoService.findById(id);
        UsuarioEntity usuario = usuarioService.findByEmail(auth.getName());

        // Solo el autor puede editar
        if (!proyecto.getAutor().getId().equals(usuario.getId())) {
            return "redirect:/proyectos";
        }

        model.addAttribute("proyecto", proyecto);
        model.addAttribute("estados", EstadoProyecto.values());
        return "vistas/proyectos/editar";
    }

    @PostMapping("/editar/{id}")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO')")
    public String editarGuardar(@PathVariable Long id,
                                @ModelAttribute ProyectoEntity proyectoForm,
                                Authentication auth) {
        ProyectoEntity proyecto = proyectoService.findById(id);
        UsuarioEntity usuario = usuarioService.findByEmail(auth.getName());

        if (!proyecto.getAutor().getId().equals(usuario.getId())) {
            return "redirect:/proyectos";
        }

        // Actualizar campos
        proyecto.setTitulo(proyectoForm.getTitulo());
        proyecto.setCategoria(proyectoForm.getCategoria());
        proyecto.setDescripcionCorta(proyectoForm.getDescripcionCorta());
        proyecto.setDescripcionLarga(proyectoForm.getDescripcionLarga());
        proyecto.setObjetivo(proyectoForm.getObjetivo());
        proyecto.setTecnologias(proyectoForm.getTecnologias());
        proyecto.setEquipo(proyectoForm.getEquipo());
        proyecto.setLogros(proyectoForm.getLogros());
        proyecto.setDesafios(proyectoForm.getDesafios());
        proyecto.setDuracion(proyectoForm.getDuracion());
        proyecto.setEstado(proyectoForm.getEstado());
        proyecto.setPorcentajeAvance(proyectoForm.getPorcentajeAvance());
        proyecto.setImagenPrincipal(proyectoForm.getImagenPrincipal());
        proyecto.setPdfUrl(proyectoForm.getPdfUrl());
        proyecto.setFechaActualizacion(LocalDateTime.now());
        // Si estaba RECHAZADO, vuelve a BORRADOR al editar
        if ("RECHAZADO".equals(proyecto.getEstadoAprobacion())) {
            proyecto.setEstadoAprobacion("BORRADOR");
        }

        proyectoService.save(proyecto);
        return "redirect:/proyectos/mis";
    }

    // ─── ELIMINAR ────────────────────────────────────────────

    @PostMapping("/eliminar/{id}")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO','ADMIN')")
    public String eliminar(@PathVariable Long id, Authentication auth) {
        ProyectoEntity proyecto = proyectoService.findById(id);
        UsuarioEntity usuario = usuarioService.findByEmail(auth.getName());

        boolean esAutor = proyecto.getAutor().getId().equals(usuario.getId());
        boolean esAdmin = usuario.getUseTip().name().equals("ADMIN");

        if (esAutor || esAdmin) {
            proyectoService.deleteById(id);
        }

        return "redirect:/proyectos/mis";
    }

    // ─── FLUJO APROBACIÓN ────────────────────────────────────

    @PostMapping("/enviar/{id}")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO')")
    public String enviarARevision(@PathVariable Long id, Authentication auth) {
        ProyectoEntity proyecto = proyectoService.findById(id);
        UsuarioEntity usuario = usuarioService.findByEmail(auth.getName());

        if (proyecto.getAutor().getId().equals(usuario.getId())) {
            proyectoService.enviarARevision(id);
        }

        return "redirect:/proyectos/mis";
    }

    // ─── COLABORADORES (ADMIN/INVESTIGADOR asigna ESTUDIANTE) ─

    @PostMapping("/colaborador/agregar")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO','ADMIN')")
    public String agregarColaborador(@RequestParam Long proyectoId,
                                     @RequestParam Integer usuarioId) {
        proyectoService.agregarColaborador(proyectoId, usuarioId);
        return "redirect:/proyectos/detalle/" + proyectoId;
    }

    @PostMapping("/colaborador/quitar")
    @PreAuthorize("hasAnyRole('INVESTIGADOR','FUNDADOR','ACADEMICO','ADMIN')")
    public String quitarColaborador(@RequestParam Long proyectoId,
                                    @RequestParam Integer usuarioId) {
        proyectoService.quitarColaborador(proyectoId, usuarioId);
        return "redirect:/proyectos/detalle/" + proyectoId;
    }
}