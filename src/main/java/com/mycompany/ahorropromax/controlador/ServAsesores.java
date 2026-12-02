package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.negocio.*;
import com.mycompany.ahorropromax.persistencia.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public class ServAsesores extends HttpServlet {

    private final AsesorDAO asesorDAO = new AsesorDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getPathInfo();
        if (path == null || path.equals("/")) path = "/listar";

        switch (path) {
            case "/listar":
                listarAsesores(request, response);
                break;
            case "/nuevo":
                request.getRequestDispatcher("/WEB-INF/views/asesor/registroAsesor.jsp").forward(request, response);
                break;
            case "/eliminar":
                eliminarAsesor(request, response);
                break;
            case "/cambiar-estado":
                cambiarEstado(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String path = request.getPathInfo();
        if ("/registrar".equals(path)) {
            registrarAsesor(request, response);
        }
    }

    private void listarAsesores(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Asesor> asesores = asesorDAO.listar();
            
            // Cargar el estado del usuario asociado para cada asesor
            for (Asesor ase : asesores) {
                Usuario u = usuarioDAO.buscarPorPersona(ase.getId());
                if (u != null) {
                    ase.setActivo(u.isActivo());
                }
            }

            request.setAttribute("asesores", asesores);

            // Recibir mensajes o errores desde la sesión (Flash Attributes)
            HttpSession session = request.getSession();
            if (session.getAttribute("mensajeExito") != null) {
                request.setAttribute("mensaje", session.getAttribute("mensajeExito"));
                session.removeAttribute("mensajeExito");
            }
            if (session.getAttribute("mensajeError") != null) {
                request.setAttribute("error", session.getAttribute("mensajeError"));
                session.removeAttribute("mensajeError");
            }

            request.getRequestDispatcher("/WEB-INF/views/asesor/gestionAsesores.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error listando asesores: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }

    private void registrarAsesor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        try {
            String identificacion = request.getParameter("identificacion");
            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            BigDecimal salario = new BigDecimal(request.getParameter("salarioBasico"));
            String password = request.getParameter("password");

            if (asesorDAO.existeIdentificacion(identificacion)) {
                request.setAttribute("error", "Ya existe una persona con esa cédula.");
                request.getRequestDispatcher("/WEB-INF/views/asesor/registroAsesor.jsp").forward(request, response);
                return;
            }

            Asesor asesor = new Asesor(identificacion, nombres, apellidos, salario);
            asesorDAO.insertar(asesor);

            Usuario usuario = new Usuario(asesor.getId(), identificacion, 
                    HashUtil.sha256(password), Rol.ASESOR);
            usuarioDAO.insertar(usuario);

            session.setAttribute("mensajeExito", "Asesor registrado exitosamente.");
            response.sendRedirect(request.getContextPath() + "/asesor/listar");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al registrar: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/asesor/registroAsesor.jsp").forward(request, response);
        }
    }

    private void eliminarAsesor(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession();
        try {
            Usuario user = (Usuario) session.getAttribute("usuarioLogueado");
            if (user == null || user.getRol() != Rol.SUPERADMIN) {
                session.setAttribute("mensajeError", "No tiene permisos para eliminar asesores.");
                response.sendRedirect(request.getContextPath() + "/asesor/listar");
                return;
            }

            Long id = Long.parseLong(request.getParameter("id"));
            asesorDAO.eliminar(id);
            
            session.setAttribute("mensajeExito", "Asesor eliminado correctamente.");
            response.sendRedirect(request.getContextPath() + "/asesor/listar");
            
        } catch (Exception e) {
            session.setAttribute("mensajeError", "No se puede eliminar el asesor porque tiene créditos asignados en el sistema.");
            response.sendRedirect(request.getContextPath() + "/asesor/listar");
        }
    }

    private void cambiarEstado(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        HttpSession session = request.getSession();
        try {
            Long idPersona = Long.parseLong(request.getParameter("id"));
            Usuario u = usuarioDAO.buscarPorPersona(idPersona);
            if (u != null) {
                usuarioDAO.actualizarEstado(u.getId(), !u.isActivo());
                session.setAttribute("mensajeExito", "Estado del asesor actualizado.");
            }
            response.sendRedirect(request.getContextPath() + "/asesor/listar");
        } catch (Exception e) {
            session.setAttribute("mensajeError", "Error al cambiar el estado del asesor.");
            response.sendRedirect(request.getContextPath() + "/asesor/listar");
        }
    }
}