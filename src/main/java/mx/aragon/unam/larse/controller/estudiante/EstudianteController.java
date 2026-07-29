package mx.aragon.unam.larse.controller.estudiante;

import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.service.usuario.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estudiante")
@PreAuthorize("hasAnyRole('ADMIN','ESTUDIANTE')")
public class EstudianteController {

    @Autowired private UsuarioService usuarioService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        UsuarioEntity usuario = usuarioService.findByEmail(userDetails.getUsername());

        model.addAttribute("usuario", usuario);
        model.addAttribute("estadoPerfil",
                usuario.getAprobado() ? "APROBADO" : "PENDIENTE");

        // TODO Fase 4: proyectos donde colabora
        // model.addAttribute("proyectosColaborador", proyectoService.findByColaborador(usuario.getId()));

        return "vistas/estudiante/dashboard";
    }
}