package club;

/**
 * Excepción lanzada cuando se intenta afiliar un socio VIP pero se ha alcanzado el límite.
 */
public class LimiteSociosVIPException extends Exception {
    /**
     * Constructor con mensaje personalizado.
     * @param mensaje Mensaje de la excepción.
     */
    public LimiteSociosVIPException(String mensaje) {
        super(mensaje);
    }
}

