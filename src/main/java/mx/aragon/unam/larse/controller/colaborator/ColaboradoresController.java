package mx.aragon.unam.larse.controller.colaborator;

import mx.aragon.unam.larse.model.usuario.TipoUsuario;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.service.usuario.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/colaboradores")
public class ColaboradoresController {

    private final UsuarioService usuarioService;

    public ColaboradoresController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/estudiantes")
    public String estudiantes(Model model) {
        model.addAttribute("titulo", "Estudiantes");

        List<UsuarioEntity> estudiantes =
                usuarioService.findByTipo(String.valueOf(TipoUsuario.ESTUDIANTE));
        model.addAttribute("estudiantes", estudiantes);

        return "vistas/colaboradores/estudiantes";
    }
    @GetMapping("/fundadores")
    public String fundadores(Model model) {

        model.addAttribute("titulo", "Fundadores");

        List<UsuarioEntity> fundadores =
                usuarioService.findByTipo(String.valueOf(TipoUsuario.FUNDADOR));
        model.addAttribute("fundadores", fundadores);

        List<UsuarioEntity> investigadores =
                usuarioService.findByTipo(String.valueOf(TipoUsuario.INVESTIGADOR));
        model.addAttribute("investigadores", investigadores);

        return "vistas/colaboradores/fundadores";
    }
    @GetMapping("/profesores")
    public String profesores(Model model) {

        model.addAttribute("titulo", "Academicos");

        List<UsuarioEntity> investigadores =
                usuarioService.findByTipo(String.valueOf(TipoUsuario.ACADEMICO));
        model.addAttribute("profesores", investigadores);

        return "vistas/colaboradores/profesores";
    }
}
