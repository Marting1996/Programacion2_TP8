package parte1;

import java.util.Arrays;

/**
 *
 * @author marti
 */
public class Main {

    public static void main(String[] args) {
        try {
            Cliente cliente = new Cliente("Martin");
            
            Producto p1 = new Producto("Auriculares", 1500);
            Producto p2 = new Producto("Mouse", 1000);
            
            Pedido pedido = new Pedido(Arrays.asList(p1, p2), cliente);
            System.out.println("Total del pedido: $" + pedido.calcularTotal());
            
            pedido.cambiarEstado("En preparacion");
            
            PagoConDescuento medioPago = new TarjetaCredito(); // Puede cambiar a MercadoPago
            double totalConDescuento = medioPago.aplicarDescuento(pedido.calcularTotal());
            medioPago.procesarPago(totalConDescuento);
            
            pedido.cambiarEstado("Enviado");
                    
                  
        } catch (IllegalArgumentException e) {
            System.out.println("Error de negocio: " + e.getMessage());
        } catch(Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
    
}
