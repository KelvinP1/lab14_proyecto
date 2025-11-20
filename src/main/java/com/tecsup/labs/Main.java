package com.tecsup.labs;

/**
 * Clase principal para ejecutar pruebas simples del servicio.
 */
public final class Main {

    /**
     * Constructor privado para evitar instanciación.
     */
    private Main() {
        throw new UnsupportedOperationException(
                "Clase Main no debe ser instanciada."
        );
    }

    /**
     * Método principal.
     *
     * @param args argumentos de ejecución
     */
    public static void main(final String[] args) {

        UserRegistrationService service =
                new UserRegistrationService();

        service.registerUser(
                "juan",
                "123",
                "juan@correo.com"
        );
        System.out.println(service.getLastErrorMessage());

        service.registerUser(
                null,
                "12345678",
                "correo-malo"
        );
        System.out.println(service.getLastErrorMessage());

        service.registerUser(
                "error",
                "12345678",
                "error@correo.com"
        );
        System.out.println(service.getLastErrorMessage());
    }
}
