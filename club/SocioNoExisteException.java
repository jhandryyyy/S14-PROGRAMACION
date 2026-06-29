package club;

public class SocioNoExisteException extends Exception {
    public SocioNoExisteException(String cedula) {
        super("No existe un socio registrado con la cédula: " + cedula);
    }
}