package parte1;

/**
 *
 * @author marti
 */
public class MercadoPago implements PagoConDescuento, Pago {

    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.95;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago procesado con MercadoPago por $" + monto );
    }
    
}
