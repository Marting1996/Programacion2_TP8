package parte1;

import java.util.List;

/**
 *
 * @author marti
 */
public class Pedido implements Pagable {
    private List<Producto> productos;
    private Cliente cliente;
    private String estado;

    public Pedido(List<Producto> productos, Cliente cliente) {
        if(productos == null || productos.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos un producto");
        }
        this.productos = productos;
        this.cliente = cliente;
        this.estado = "Pendiente";
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }
    
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        cliente.notificar("El esado del pedido cambio a: " + nuevoEstado);
    }
    
    public String getEstado() { return estado; }
    
    
}
