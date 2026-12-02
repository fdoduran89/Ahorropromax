package com.mycompany.ahorropromax.controlador;

import com.mycompany.ahorropromax.servicios.ResultadoCargaMasiva;
import com.mycompany.ahorropromax.servicios.ServicioClienteCorporativo;
import com.mycompany.ahorropromax.servicios.ServicioExcel;
import com.mycompany.ahorropromax.negocio.ClienteCorporativo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import jakarta.servlet.annotation.MultipartConfig;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@MultipartConfig
public class ServCargaMasiva extends HttpServlet {

    private final ServicioExcel servicioExcel = new ServicioExcel();
    private final ServicioClienteCorporativo servicioEmpresa = new ServicioClienteCorporativo();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Cargar la lista de empresas para el combo
            List<ClienteCorporativo> empresas = servicioEmpresa.listar();
            request.setAttribute("empresas", empresas);
            request.getRequestDispatcher("/WEB-INF/views/empleado/cargaEmpleados.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error cargando empresas: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            Long idEmpresa = Long.parseLong(request.getParameter("idEmpresa"));
            Part filePart = request.getPart("archivoExcel");

            if (filePart == null || filePart.getSize() == 0) {
                request.setAttribute("error", "Debe seleccionar un archivo Excel válido.");
                doGet(request, response);
                return;
            }

            try (InputStream inputStream = filePart.getInputStream()) {
                ResultadoCargaMasiva resultado = servicioExcel.cargar(inputStream, idEmpresa);
                request.setAttribute("resultado", resultado);
                request.getRequestDispatcher("/WEB-INF/views/empleado/resultadoCarga.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al procesar el archivo: " + e.getMessage());
            doGet(request, response);
        }
    }
}