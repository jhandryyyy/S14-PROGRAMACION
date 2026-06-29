package club;

/**
 * Excepción lanzada cuando un parámetro es inválido (nulo, vacío, etc.).
 */
public class ParametroInvalidoException extends Exception {
    /**
     * Constructor con mensaje personalizado.
     * @param mensaje Mensaje de la excepción.
     */
    public ParametroInvalidoException(String mensaje) {
        super(mensaje);
    }
}

