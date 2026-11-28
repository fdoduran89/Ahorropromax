package com.mycompany.ahorropromax.servicios;

import com.mycompany.ahorropromax.negocio.HashUtil;
import com.mycompany.ahorropromax.negocio.Usuario;
import com.mycompany.ahorropromax.persistencia.UsuarioDAO;

public class ServicioAutenticacion {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    /**
     * Valida las credenciales de un usuario.
     * @param username La cédula del usuario.
     * @param password La contraseña en texto plano.
     * @return El objeto Usuario si las credenciales son correctas y está activo, null en caso contrario.
     */
    public Usuario iniciarSesion(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            return null;
        }

        // 1. Buscar el usuario por su cédula (username)
        Usuario usuario = usuarioDAO.buscarPorUsername(username.trim());

        // 2. Si no existe, retornar null
        if (usuario == null) {
            return null;
        }

        // 3. Si está inactivo, retornar null (el Director lo deshabilitó)
        if (!usuario.isActivo()) {
            return null;
        }

        // 4. Encriptar la contraseña ingresada y compararla con la BD
        String hashIngresado = HashUtil.sha256(password);
        
        if (usuario.getPasswordHash().equalsIgnoreCase(hashIngresado)) {
            return usuario;
        }

        return null;
    }
}