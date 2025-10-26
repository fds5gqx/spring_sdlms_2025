package org.zerock.sd_lms.security.handler;

import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Log4j2
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        List<String> roleNames = new ArrayList<>();

        authorities.forEach(auth -> {
            roleNames.add(auth.getAuthority());
        });

        if(roleNames.contains("ROLE_ADMIN")){
            response.sendRedirect("/sample/admin");

            return;
        }

        if(roleNames.contains("ROLE_MANAGER")){
            response.sendRedirect("/sample/manager");

            return;
        }

        if(roleNames.contains("ROLE_USER")){
            response.sendRedirect("/board/list");

            return;
        }

    }

}
