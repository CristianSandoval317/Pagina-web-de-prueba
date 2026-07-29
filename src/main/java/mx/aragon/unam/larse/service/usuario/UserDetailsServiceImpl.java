package mx.aragon.unam.larse.service.usuario;

import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import mx.aragon.unam.larse.repository.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        UsuarioEntity usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        String rol = switch (usuario.getUseTip()) {
            case ADMIN -> "ROLE_ADMIN";
            case EDIT -> "ROLE_" + usuario.getTipo().name();
            case READ -> "ROLE_ESTUDIANTE";
        };

        return User.builder()
                .username(usuario.getEmail())
                .password(usuario.getContrasenaHash())
                .authorities(List.of(new SimpleGrantedAuthority(rol)))
                .accountLocked(!usuario.getAprobado())
                .disabled(!usuario.getActivo())
                .build();
    }
}