package com.sb.task.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    //Inyeccion de dependencias por constructor
    private final JwtTokenProvider jwtTokenProvider;
    private final CustomUserDetailsService customUserDetailsService;

    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider, CustomUserDetailsService customUserDetailsService) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.customUserDetailsService = customUserDetailsService;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        // 1. Obtener header
        String authHeader = request.getHeader("Authorization");

        String token = null;
        String username = null;

        // 2. Validar el formato "Bearer ..."
        if (authHeader != null && authHeader.startsWith("Bearer ")){
            token = authHeader.substring(7); // quitar "Bearer "
            username = jwtTokenProvider.getUsernameFromToken(token);
        }

        // 3. Si hay usuario y no está autenticado aún
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null){

            // 4. Cargar usuario desde DB
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

            // 5. Validar token
            if (jwtTokenProvider.validateToken(token)){

                // 6. Crear autenticación
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null,userDetails.getAuthorities()
                );

                // 7. Detalles adicionales
                authToken.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                // 8. Guardar en contexto de seguridad
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        // 9. Continuar flujo
        filterChain.doFilter(request, response);
    }
}
