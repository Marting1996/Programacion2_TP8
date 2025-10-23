package parte1;

/**
 *
 * @author marti
 */
public class TarjetaCredito implements PagoConDescuento, Pago {

    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.90;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago procesado con tarjeta por $" + monto);
    }
    
    
}
