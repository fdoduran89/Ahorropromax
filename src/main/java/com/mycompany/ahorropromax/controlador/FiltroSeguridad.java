package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.negocio.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/*")
public class FiltroSeguridad implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String path = req.getRequestURI().substring(req.getContextPath().length());

        // 1. Permitir acceso a recursos estáticos y al login
        if (path.startsWith("/login") || path.startsWith("/css") || path.startsWith("/js") || path.startsWith("/favicon")) {
            chain.doFilter(request, response);
            return;
        }

        // 2. Verificar si hay sesión
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuarioLogueado") : null;

        if (usuario == null) {
            // No hay sesión, redirigir al login
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // 3. Reglas de Roles para Zonas Protegidas
        boolean esAdmin = usuario.getRol().name().equals("DIRECTOR") || usuario.getRol().name().equals("SUPERADMIN");

        // Si intenta entrar a Empresas o Empleados y no es Admin, redirigir al inicio
        if ((path.startsWith("/empresa") || path.startsWith("/empleado/listar")) && !esAdmin) {
            res.sendRedirect(req.getContextPath() + "/");
            return;
        }

        // Si pasa todas las validaciones, dejarlo pasar
        chain.doFilter(request, response);
    }
}