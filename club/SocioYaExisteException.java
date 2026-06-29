package club;

/**
 * Excepción lanzada cuando se intenta afiliar un socio que ya existe.
 */
public class SocioYaExisteException extends Exception {
    /**
     * Constructor con mensaje personalizado.
     * @param mensaje Mensaje de la excepción.
     */
    public SocioYaExisteException(String mensaje) {
        super(mensaje);
    }
}

