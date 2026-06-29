package club;

/**
 * Excepción lanzada cuando un monto es inválido (negativo, excede límites, etc.).
 */
public class MontoInvalidoException extends Exception {
    /**
     * Constructor con mensaje personalizado.
     * @param mensaje Mensaje de la excepción.
     */
    public MontoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

