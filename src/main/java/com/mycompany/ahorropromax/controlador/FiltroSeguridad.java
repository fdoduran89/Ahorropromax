package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.negocio.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

// El filtro atrapa TODAS las peticiones
@WebFilter("/*") 
public class FiltroSeguridad implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String path = req.getRequestURI().substring(req.getContextPath().length());

        // 1. Permitir siempre el acceso al login, logout y recursos estáticos (CSS, imágenes)
        if (path.startsWith("/login") || path.startsWith("/logout") || 
            path.startsWith("/css") || path.startsWith("/js") || path.startsWith("/images")) {
            chain.doFilter(request, response);
            return;
        }

        // 2. Si el usuario no está logueado, lo pateamos al login
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuarioLogueado") : null;
        if (usuario == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // 3. Control de Acceso por Roles
        boolean esAdmin = usuario.getRol().name().equals("DIRECTOR") || usuario.getRol().name().equals("SUPERADMIN");

        // Si el Asesor intenta entrar a Empresas, Empleados (gestión) o Prueba BD, lo devolvemos al inicio
        if (!esAdmin) {
            if (path.startsWith("/empresa") || 
                path.equals("/empleado/listar") || 
                path.equals("/prueba-conexion")) {
                
                res.sendRedirect(req.getContextPath() + "/");
                return;
            }
        }

        // Si pasa todas las validaciones, lo dejamos continuar
        chain.doFilter(request, response);
    }
}   