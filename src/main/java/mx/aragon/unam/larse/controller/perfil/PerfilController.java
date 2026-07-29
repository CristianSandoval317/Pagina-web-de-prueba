package mx.aragon.unam.larse.controller.perfil;

import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.service.perfil.PerfilService;
import mx.aragon.unam.larse.service.usuario.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/perfil")
public class PerfilController {

    @Autowired private UsuarioService usuarioService;
    @Autowired private PerfilService perfilService;

    @GetMapping("/editar")
    public String editar(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        UsuarioEntity usuario = usuarioService.findByEmail(userDetails.getUsername());
        boolean tienePendiente = perfilService.tieneCambioPendiente(usuario.getId());

        model.addAttribute("usuario", usuario);
        model.addAttribute("tienePendiente", tienePendiente);
        return "vistas/perfil/editar";
    }

    @PostMapping("/borrador")
    public String guardarBorrador(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam String nombres,
            @RequestParam String apPaterno,
            @RequestParam(required = false) String apMaterno,
            @RequestParam(required = false) String telefono,
            @RequestParam(required = false) String biografia,
            @RequestParam(required = false) String formacion,
            @RequestParam(required = false) String especialidades,
            RedirectAttributes ra) {

        UsuarioEntity usuario = usuarioService.findByEmail(userDetails.getUsername());

        UsuarioEntity datos = new UsuarioEntity();
        datos.setNombres(nombres);
        datos.setApPaterno(apPaterno);
        datos.setApMaterno(apMaterno);
        datos.setTelefono(telefono);
        datos.setBiografia(biografia);
        datos.setFormacion(formacion);
        perfilService.guardarBorrador(usuario.getId(), datos);
        ra.addFlashAttribute("mensaje", "Borrador guardado correctamente.");
        return "redirect:/perfil/editar";
    }

    @PostMapping("/revision")
    public String enviarRevision(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam String nombres,
            @RequestParam String apPaterno,
            @RequestParam(required = false) String apMaterno,
            @RequestParam(required = false) String telefono,
            @RequestParam(required = false) String biografia,
            @RequestParam(required = false) String formacion,
            @RequestParam(required = false) String especialidades,
            RedirectAttributes ra) {

        UsuarioEntity usuario = usuarioService.findByEmail(userDetails.getUsername());

        UsuarioEntity datos = new UsuarioEntity();
        datos.setNombres(nombres);
        datos.setApPaterno(apPaterno);
        datos.setApMaterno(apMaterno);
        datos.setTelefono(telefono);
        datos.setBiografia(biografia);
        datos.setFormacion(formacion);
        perfilService.enviarARevision(usuario.getId(), datos);
        ra.addFlashAttribute("mensaje", "Perfil enviado a revisión. El administrador lo aprobará pronto.");
        return "redirect:/perfil/editar";
    }
}