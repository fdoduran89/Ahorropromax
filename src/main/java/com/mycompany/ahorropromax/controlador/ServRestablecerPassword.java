package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.servicios.ServicioRecuperacion;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ServRestablecerPassword extends HttpServlet {

    private final ServicioRecuperacion servicio = new ServicioRecuperacion();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String token = request.getParameter("token");
        request.setAttribute("token", token);
        request.getRequestDispatcher("/WEB-INF/views/restablecerPassword.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String token = request.getParameter("token");
        String nuevaPassword = request.getParameter("nuevaPassword");
        
        try {
            boolean exito = servicio.cambiarPasswordConToken(token, nuevaPassword);
            
            if (exito) {
                request.setAttribute("mensaje", "Contraseña actualizada correctamente. Ya puede iniciar sesión.");
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "El enlace de recuperación es inválido o ha expirado.");
                request.getRequestDispatcher("/WEB-INF/views/restablecerPassword.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al restablecer la contraseña: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/restablecerPassword.jsp").forward(request, response);
        }
    }
}