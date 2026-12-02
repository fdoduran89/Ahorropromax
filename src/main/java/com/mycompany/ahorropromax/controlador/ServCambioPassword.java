package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.negocio.HashUtil;
import com.mycompany.ahorropromax.negocio.Usuario;
import com.mycompany.ahorropromax.persistencia.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class ServCambioPassword extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/cambiarPassword.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Usuario user = (Usuario) session.getAttribute("usuarioLogueado");
        
        String actual = request.getParameter("actual");
        String nueva = request.getParameter("nueva");
        
        if (user.getPasswordHash().equals(HashUtil.sha256(actual))) {
            user.setPasswordHash(HashUtil.sha256(nueva));
            usuarioDAO.actualizarPassword(user.getId(), user.getPasswordHash());
            request.setAttribute("mensaje", "Contraseña actualizada correctamente.");
        } else {
            request.setAttribute("error", "La contraseña actual no es correcta.");
        }
        doGet(request, response);
    }
}