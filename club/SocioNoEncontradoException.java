package club;

/**
 * Excepción lanzada cuando no se encuentra un socio con la cédula especificada.
 */
public class SocioNoEncontradoException extends Exception {
    /**
     * Constructor con mensaje personalizado.
     * @param mensaje Mensaje de la excepción.
     */
    public SocioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}

