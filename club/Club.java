package club;
import java.util.ArrayList;
import club.Socio.Tipo;

public class Club {

    public final static int MAXIMO_VIP = 3;
    private ArrayList<Socio> socios;

    public Club( ) {
        socios = new ArrayList<Socio>( );
    }

    public ArrayList<Socio> darSocios( ) { return socios; }

    public void afiliarSocio( String pCedula, String pNombre, Tipo pTipo ) throws SocioExistenteException, ClubException {
        Socio s = buscarSocio( pCedula );
        if( s != null ) {
            throw new SocioExistenteException(pCedula);
        }
        if( pTipo == Tipo.VIP && contarSociosVIP( ) == MAXIMO_VIP ) {
            throw new ClubException("El club en el momento no acepta más socios VIP.");
        }
        Socio nuevoSocio = new Socio( pCedula, pNombre, pTipo );
        socios.add( nuevoSocio );
    }

    public Socio buscarSocio( String pCedulaSocio ) {
        for( Socio s : socios ) {
            if( s.darCedula( ).equals( pCedulaSocio ) ) {
                return s;
            }
        }
        return null;
    }

    public int contarSociosVIP( ) {
        int conteo = 0;
        for( Socio socio : socios ) {
            if( socio.darTipo( ) == Tipo.VIP ) conteo++;
        }
        return conteo;
    }

    public ArrayList<String> darAutorizadosSocio( String pCedulaSocio ) throws SocioNoExisteException {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) throw new SocioNoExisteException(pCedulaSocio);

        ArrayList<String> autorizados = new ArrayList<String>( );
        autorizados.add( s.darNombre( ) );
        autorizados.addAll( s.darAutorizados( ) );
        return autorizados;
    }

    public void agregarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado ) throws SocioNoExisteException, ClubException {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) throw new SocioNoExisteException(pCedulaSocio);
        s.agregarAutorizado( pNombreAutorizado );
    }

    public void eliminarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado ) throws SocioNoExisteException, ClubException {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) throw new SocioNoExisteException(pCedulaSocio);
        s.eliminarAutorizado( pNombreAutorizado );
    }

    public void registrarConsumo( String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor ) throws SocioNoExisteException, ClubException, MontoInvalidoException, ParametroInvalidoException {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) throw new SocioNoExisteException(pCedulaSocio);
        s.registrarConsumo( pNombreCliente, pConcepto, pValor );
    }

    public ArrayList<Factura> darFacturasSocio( String pCedulaSocio ) throws SocioNoExisteException {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) throw new SocioNoExisteException(pCedulaSocio);
        return s.darFacturas( );
    }

    public void pagarFacturaSocio( String pCedulaSocio, int pFacturaIndice ) throws SocioNoExisteException, ClubException {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) throw new SocioNoExisteException(pCedulaSocio);
        s.pagarFactura( pFacturaIndice );
    }

    public void aumentarFondosSocio( String pCedulaSocio, double pValor ) throws SocioNoExisteException, ClubException {
        Socio s = buscarSocio( pCedulaSocio );
        if (s == null) throw new SocioNoExisteException(pCedulaSocio);
        s.aumentarFondos( pValor );
    }

    // --- NUEVOS MÉTODOS REQUERIDOS ---

    /**
     * Retorna el total de consumos de un socio dado su número de cédula.
     */
    // -----------------------------------------------------------------
    // Nuevos métodos de acuerdo al enunciado
    // -----------------------------------------------------------------

    public double totalConsumosSocio(String pCedula) throws Exception {
        Socio s = buscarSocio(pCedula);
        if (s == null) {
            throw new Exception("No existe un socio con esa cédula.");
        }
        double total = 0;
        for (Factura f : s.darFacturas()) {
            total += f.darValor();
        }
        return total;
    }

    public boolean sePuedeEliminarSocio(String pCedula) throws Exception {
        Socio s = buscarSocio(pCedula);
        if (s == null) {
            throw new Exception("No existe un socio con esa cédula.");
        }
        if (s.darTipo() == Tipo.VIP) {
            throw new Exception("No se pueden eliminar socios de tipo VIP.");
        }
        if (!s.darFacturas().isEmpty()) {
            throw new Exception("No se pueden eliminar socios con facturas pendientes de pago.");
        }
        if (s.darAutorizados().size() > 1) {
            throw new Exception("No se puede eliminar un socio con más de un autorizado.");
        }
        return true;
    }
}