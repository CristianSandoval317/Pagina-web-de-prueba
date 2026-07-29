package mx.aragon.unam.larse.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RedirectRoll implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            response.sendRedirect("/admin/dashboard");
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_INVESTIGADOR"))
                || authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ACADEMICO"))
                || authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_FUNDADOR"))) {
            response.sendRedirect("/investigador/dashboard");
        } else {
            response.sendRedirect("/estudiante/dashboard");
        }
    }
}