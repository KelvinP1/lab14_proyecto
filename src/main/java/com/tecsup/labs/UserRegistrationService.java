package com.tecsup.labs;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio para registrar usuarios con validaciones mejoradas.
 */
public final class UserRegistrationService {

    /** Último mensaje de error registrado. */
    private String lastErrorMessage = "";

    /** Lista de usuarios registrados. */
    private final List<String> users = new ArrayList<>();

    /** Longitud mínima permitida para contraseñas. */
    private static final int MIN_PASSWORD_LENGTH = 8;

    /**
     * Constructor del servicio.
     */
    public UserRegistrationService() {
        System.out.println("Servicio inicializado");
    }

    /**
     * Registra un usuario validando nombre, contraseña y correo.
     *
     * @param username nombre de usuario (no null)
     * @param password contraseña (min 8 caracteres)
     * @param email correo válido
     * @return true si se registra correctamente, false en caso contrario
     */
    public boolean registerUser(final String username,
                                final String password,
                                final String email) {

        if (username == null || username.trim().isEmpty()) {
            lastErrorMessage = "El nombre de usuario no es válido.";
            return false;
        }

        if (password == null) {
            lastErrorMessage = "La contraseña es null.";
            return false;
        }

        if (password.length() < MIN_PASSWORD_LENGTH) {
            lastErrorMessage = "La contraseña es muy corta.";
            return false;
        }

        if (email == null || !email.contains("@") || !email.contains(".")) {
            lastErrorMessage = "El correo electrónico no es válido.";
            return false;
        }

        try {
            saveUser(username);
        } catch (Exception e) {
            lastErrorMessage = "Error al guardar usuario.";
            return false;
        }

        System.out.println("Usuario registrado: " + username);
        return true;
    }

    /**
     * Guarda un usuario en memoria.
     *
     * @param username nombre del usuario
     * @throws Exception si el nombre no está permitido
     */
    private void saveUser(final String username) throws Exception {
        if ("error".equals(username)) {
            throw new Exception("Nombre de usuario no permitido.");
        }
        users.add(username);
    }

    /**
     * Método que devuelve la longitud de un string.
     *
     * @param s cadena
     * @return longitud o -1 si es null
     */
    public int getLength(final String s) {
        if (s == null) {
            return -1;
        }
        return s.length();
    }

    /**
     * Obtiene el último mensaje de error.
     *
     * @return mensaje de error
     */
    public String getLastErrorMessage() {
        return lastErrorMessage;
    }
}
