package mx.aragon.unam.larse.controller.auth;

import mx.aragon.unam.larse.model.usuario.TipoUsuario;
import mx.aragon.unam.larse.model.usuario.UserT;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.repository.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error,
                        @RequestParam(required = false) String logout,
                        Model model) {
        if (error != null) model.addAttribute("error", "Credenciales incorrectas o cuenta no aprobada.");
        if (logout != null) model.addAttribute("mensaje", "Sesión cerrada correctamente.");
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("tipos", TipoUsuario.values());
        return "auth/register";
    }

    @PostMapping("/register")
    public String registrar(
            @RequestParam String nombres,
            @RequestParam String apPaterno,
            @RequestParam(required = false) String apMaterno,
            @RequestParam String email,
            @RequestParam String linkedin,
            @RequestParam String contrasena,
            @RequestParam String tipo,
            @RequestParam(required = false) String telefono,
            Model model) {

        // Validar email duplicado
        if (usuarioRepository.existsByEmail(email)) {
            model.addAttribute("error", "El correo ya está registrado.");
            model.addAttribute("tipos", TipoUsuario.values());
            return "auth/register";
        }

        // Validar linkedin duplicado
        if (usuarioRepository.existsByLinkedin(linkedin)) {
            model.addAttribute("error", "El LinkedIn ya está registrado.");
            model.addAttribute("tipos", TipoUsuario.values());
            return "auth/register";
        }

        UsuarioEntity nuevo = UsuarioEntity.builder()
                .nombres(nombres)
                .apPaterno(apPaterno)
                .apMaterno(apMaterno)
                .email(email)
                .linkedin(linkedin)
                .contrasenaHash(passwordEncoder.encode(contrasena))
                .tipo(TipoUsuario.valueOf(tipo))
                .useTip(UserT.READ)          // por defecto READ
                .activo(true)
                .aprobado(false)             // pendiente de aprobación
                .telefono(telefono)
                .fechaRegistro(LocalDateTime.now())
                .build();

        usuarioRepository.save(nuevo);

        model.addAttribute("mensaje", "Registro exitoso. Tu cuenta está pendiente de aprobación por el administrador.");
        return "auth/login";
    }
}