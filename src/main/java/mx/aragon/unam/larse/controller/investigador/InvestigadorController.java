package mx.aragon.unam.larse.controller.investigador;

import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.service.proyecto.ProyectoService;
import mx.aragon.unam.larse.service.usuario.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/investigador")
@PreAuthorize("hasAnyRole('ADMIN','INVESTIGADOR','ACADEMICO','FUNDADOR')")
public class InvestigadorController {

    @Autowired private UsuarioService usuarioService;
    @Autowired private ProyectoService proyectoService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        UsuarioEntity usuario = usuarioService.findByEmail(userDetails.getUsername());

        model.addAttribute("usuario", usuario);
        model.addAttribute("misProyectos",
                proyectoService.findByAutor(usuario.getId()));
        model.addAttribute("estadoPerfil",
                usuario.getAprobado() ? "APROBADO" : "PENDIENTE");

        return "vistas/investigador/dashboard";
    }
}