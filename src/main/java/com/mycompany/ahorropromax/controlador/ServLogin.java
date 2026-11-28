package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.negocio.Usuario;
import com.mycompany.ahorropromax.servicios.ServicioAutenticacion;

import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

//@WebServlet("/login")
public class ServLogin extends HttpServlet {

    private final ServicioAutenticacion servicioAuth = new ServicioAutenticacion();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Si ya hay una sesión iniciada, redirigir al inicio
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("usuarioLogueado") != null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }
        
        // Mostrar el formulario de login
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Usuario usuario = servicioAuth.iniciarSesion(username, password);

        if (usuario != null) {
            // Login exitoso: Guardar en sesión
            HttpSession session = request.getSession(true);
            session.setAttribute("usuarioLogueado", usuario);
            
            // Redirigir al inicio
            response.sendRedirect(request.getContextPath() + "/");
        } else {
            // Login fallido
            request.setAttribute("error", "Cédula o contraseña incorrectos, o usuario inactivo.");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
}