package club;
import java.util.ArrayList;

public class Socio {
    public enum Tipo {
        VIP, REGULAR
    }

    public final static double FONDOS_INICIALES_REGULARES = 50;
    public final static double FONDOS_INICIALES_VIP = 100;
    public final static double MONTO_MAXIMO_REGULARES = 1000;
    public final static double MONTO_MAXIMO_VIP = 5000;

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSubscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio( String pCedula, String pNombre, Tipo pTipo ) {
        cedula = pCedula;
        nombre = pNombre;
        tipoSubscripcion = pTipo;

        switch( tipoSubscripcion ) {
            case VIP:
                fondos = FONDOS_INICIALES_VIP;
                break;
            default:
                fondos = FONDOS_INICIALES_REGULARES;
        }

        facturas = new ArrayList<Factura>( );
        autorizados = new ArrayList<String>( );
    }

    public String darNombre( ) { return nombre; }
    public String darCedula( ) { return cedula; }
    public double darFondos( ) { return fondos; }
    public Tipo darTipo( ) { return tipoSubscripcion; }
    public ArrayList<Factura> darFacturas( ) { return facturas; }
    public ArrayList<String> darAutorizados( ) { return autorizados; }

    private boolean existeAutorizado( String pNombreAutorizado ) {
        for( String a : autorizados ) {
            if( a.equals( pNombreAutorizado ) ) return true;
        }
        return false;
    }

    private boolean tieneFacturaAsociada( String pNombreAutorizado) {
        for( Factura factura : facturas ) {
            if( factura.darNombre( ).equals( pNombreAutorizado ) ) return true;
        }
        return false;
    }

    public void aumentarFondos( double pFondos ) throws ClubException
    {
        if( tipoSubscripcion == Tipo.VIP && pFondos + fondos > MONTO_MAXIMO_VIP )
        {
            throw new ClubException("Con este monto se excederían los fondos máximos de un socio VIP, ingrese una cantidad menor" );
        }
        else if( tipoSubscripcion == Tipo.REGULAR && pFondos + fondos > MONTO_MAXIMO_REGULARES )
        {
            throw new ClubException( "Con este monto se excederían los fondos máximos de un socio regular, ingrese una cantidad menor" );
        }
        else
        {
            fondos = fondos + pFondos;
        }
    }

    public void registrarConsumo( String pNombre, String pConcepto, double pValor ) throws ClubException, ParametroInvalidoException, MontoInvalidoException {
        if( pValor > fondos )
        {
            throw new ClubException( "El socio no posee fondos suficientes para este consumo" );
        }
        else
        {
            Factura nuevaFactura = new Factura( pNombre, pConcepto, pValor );
            facturas.add( nuevaFactura );
        }
    }

    public void agregarAutorizado( String pNombreAutorizado ) throws ClubException
    {
        // Verificar que el nombre del socio no es el mismo del que se quiere autorizar
        if( pNombreAutorizado.equals( darNombre( ) ) )
        {
            throw new ClubException( "No puede agregar el socio como autorizado." );
        }

        // Verificar que el socio posee fondos para financiar un nuevo autorizado
        if( fondos == 0 )
        {
            throw new ClubException( "El socio no tiene fondos para financiar un nuevo autorizado." );
        }
        // Si el nombre no existía entonces lo agregamos
        if( !existeAutorizado( pNombreAutorizado ) )
        {
            autorizados.add( pNombreAutorizado );
        }
        else
        {
            throw new ClubException("El autorizado ya existe." );
        }
    }

    public void eliminarAutorizado( String pNombreAutorizado ) throws ClubException
    {
        boolean encontro = false;
        int numAutorizados = autorizados.size( );
        if(tieneFacturaAsociada( pNombreAutorizado )){
            throw new ClubException( pNombreAutorizado + " tiene una factura sin pagar.");
        }
        for( int i = 0; i < numAutorizados && !encontro; i++ )
        {
            String a = autorizados.get( i );
            if( a.equals( pNombreAutorizado ) )
            {
                encontro = true;
                autorizados.remove( i );
            }
        }
    }

    public void pagarFactura( int pIndiceFactura ) throws ClubException
    {
        Factura factura = facturas.get( pIndiceFactura );
        if( factura.darValor( ) > fondos )
        {
            throw new ClubException( "El socio no posee fondos suficientes para pagar esta factura" );
        }
        else
        {
            fondos = fondos - factura.darValor( );
            facturas.remove( pIndiceFactura );
        }
    }

    public String toString( ) {
        return cedula + " - " + nombre;
    }
}