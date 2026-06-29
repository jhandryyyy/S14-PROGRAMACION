package club;

public class SocioExistenteException extends Exception {
    public SocioExistenteException(String cedula) {
        super("Ya existe un socio registrado con la cédula: " + cedula);
    }
}