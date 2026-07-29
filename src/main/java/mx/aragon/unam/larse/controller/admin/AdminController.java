package mx.aragon.unam.larse.controller.admin;

import mx.aragon.unam.larse.service.perfil.PerfilService;
import mx.aragon.unam.larse.service.proyecto.ProyectoService;
import mx.aragon.unam.larse.service.usuario.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired private UsuarioService usuarioService;
    @Autowired private ProyectoService proyectoService;
    @Autowired private PerfilService perfilService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("usuariosPendientes",   usuarioService.findPendientes().size());
        model.addAttribute("proyectosPendientes",  proyectoService.findPendientes().size());
        model.addAttribute("usuariosActivos",      usuarioService.findActivos().size());
        model.addAttribute("perfilesPendientes",   usuarioService.findPendientes());
        model.addAttribute("proyectosEnRevision",  proyectoService.findPendientes());
        model.addAttribute("cambiosPendientes",    perfilService.findPendientes());
        return "vistas/admin/dashboard";
    }

    // --- Usuarios ---
    @PostMapping("/usuarios/{id}/aprobar")
    public String aprobarUsuario(@PathVariable Integer id) {
        usuarioService.aprobar(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/usuarios/{id}/rechazar")
    public String rechazarUsuario(@PathVariable Integer id) {
        usuarioService.rechazar(id);
        return "redirect:/admin/dashboard";
    }

    // --- Proyectos ---
    @PostMapping("/proyectos/{id}/aprobar")
    public String aprobarProyecto(@PathVariable Long id) {
        proyectoService.aprobar(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/proyectos/{id}/rechazar")
    public String rechazarProyecto(@PathVariable Long id) {
        proyectoService.rechazar(id);
        return "redirect:/admin/dashboard";
    }

    // --- Cambios de perfil ---
    @PostMapping("/perfil/{id}/aprobar")
    public String aprobarCambioPerfil(@PathVariable Integer id) {
        perfilService.aprobarCambio(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/perfil/{id}/rechazar")
    public String rechazarCambioPerfil(@PathVariable Integer id) {
        perfilService.rechazarCambio(id);
        return "redirect:/admin/dashboard";
    }
}