package mx.aragon.unam.larse.controller.users;


import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.service.usuario.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;
// Endpoint para el model llenar datos
@Controller
@RequestMapping("/usuarios")
public class UsuariosController {

    private final UsuarioService usuarioService;

    public UsuariosController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Para el modal AJAX
    @GetMapping("/detalle/{id}")
    @ResponseBody
    public UsuarioEntity detalleUsuario(@PathVariable Integer id) {
        return usuarioService.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
    }

}
