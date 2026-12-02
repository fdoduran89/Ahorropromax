package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.servicios.ServicioRecuperacion;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ServSolicitarRecuperacion extends HttpServlet {

    private final ServicioRecuperacion servicio = new ServicioRecuperacion();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/solicitarRecuperacion.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String cedula = request.getParameter("username");
        
        try {
            String resultado = servicio.solicitarRecuperacion(cedula);
            
            if ("OK".equals(resultado)) {
                request.setAttribute("mensaje", "Se ha enviado un enlace de recuperación al correo asociado a su cédula.");
            } else {
                request.setAttribute("error", resultado);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error interno: " + e.getMessage());
        }
        
        request.getRequestDispatcher("/WEB-INF/views/solicitarRecuperacion.jsp").forward(request, response);
    }
}