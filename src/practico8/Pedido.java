/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Pedro
 */
class Pedido implements Pagable {
    private List<Producto> productos;
    private String estado;
    private Notificable cliente;
    
    public Pedido() {
        this.productos = new ArrayList<>();
        this.estado = "PENDIENTE";
    }
    
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }
    
    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }
    
    public void setCliente(Notificable cliente) {
        this.cliente = cliente;
    }
    
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        if (cliente != null) {
            cliente.notificar("Su pedido ha cambiado a estado: " + nuevoEstado);
        }
    }
    
    public String getEstado() {
        return estado;
    }
    
    public List<Producto> getProductos() {
        return productos;
    }
    
    public void mostrarDetalle() {
        System.out.println("\n=== DETALLE DEL PEDIDO ===");
        System.out.println("Estado: " + estado);
        System.out.println("Productos:");
        for (Producto p : productos) {
            System.out.println("  - " + p);
        }
        System.out.printf("TOTAL: $%.2f\n", calcularTotal());
    }
}
